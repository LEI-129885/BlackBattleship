package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 15:
 * Valida o acesso à página de autenticação na plataforma PaperGames.
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 userStory15;

    /**
     * Inicializa o WebDriver do Chrome e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory15 = new UserStory15(driver);
    }

    /**
     * Encerra a sessão do browser após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa a abertura da página inicial e o clique no botão para aceder à autenticação.
     *
     * @throws InterruptedException se a pausa de visualização for interrompida.
     */
    @Test
    public void testAccessLoginPage() throws InterruptedException {
        userStory15.openHomePage();
        Thread.sleep(1000);

        userStory15.openLoginPage();
        Thread.sleep(1500);

        assertTrue(userStory15.getCurrentUrl().contains("papergames.io"),
                "A página de autenticação na plataforma PaperGames deveria estar carregada.");
    }
}