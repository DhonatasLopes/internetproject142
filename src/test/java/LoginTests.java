import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoginTests {

    private WebDriver driver;
    private final String baseUrl = "https://the-internet.herokuapp.com/login";

    // Login correto da pagina
    private final String validUser = "tomsmith";
    private final String validPassword = "SuperSecretPassword!";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    private void login(String user, String pass) {
        driver.get(baseUrl);
        driver.findElement(By.id("username")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(pass);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }


    // ---------------- Teste positivo ----------------

    @Test
    @DisplayName("Login com sucesso")
    void testLoginSucesso() {
        login(validUser, validPassword);
        WebElement mensagem = driver.findElement(By.id("flash"));
        assertTrue(mensagem.getText().contains("You logged into a secure area!"));
    }

    // ---------------- Testes negativos ----------------

    @Test
    @DisplayName("Usuário correto, senha incorreta")
    void testUsuarioCorretoSenhaIncorreta() {
        login(validUser, "senhaErrada");
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your password is invalid!"));
    }

    @Test
    @DisplayName("Usuário correto, senha em branco")
    void testUsuarioCorretoSenhaEmBranco() {
        login(validUser, "");
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your password is invalid!"));
    }

    @Test
    @DisplayName("Usuário incorreto, senha correta")
    void testUsuarioIncorretoSenhaCorreta() {
        login("O_conner", validPassword);
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your username is invalid!"));
    }

    @Test
    @DisplayName("Usuário incorreto, senha incorreta")
    void testUsuarioIncorretoSenhaIncorreta() {
        login("Toretto", "1327");
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your username is invalid!"));
    }

    @Test
    @DisplayName("Usuário incorreto, senha em branco")
    void testUsuarioIncorretoSenhaEmBranco() {
        login("Charger70", "");
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your username is invalid!"));
    }

    @Test
    @DisplayName("Usuário em branco, senha correta")
    void testUsuarioEmBrancoSenhaCorreta() {
        login("", validPassword);
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your username is invalid!"));
    }

    @Test
    @DisplayName("Usuário em branco, senha incorreta")
    void testUsuarioEmBrancoSenhaIncorreta() {
        login("", "SkylineGtr");
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your username is invalid!"));
    }

    @Test
    @DisplayName("Usuário em branco, senha em branco")
    void testUsuarioEmBrancoSenhaEmBranco() {
        login("", "");
        assertTrue(driver.findElement(By.id("flash")).getText().contains("Your username is invalid!"));
    }
}