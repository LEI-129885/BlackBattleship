package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 13:
 * Valida o início e o cancelamento de uma partida de Batalha Naval contra o robot.
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 userStory13;

    /**
     * Inicializa o WebDriver do Chrome e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory13 = new UserStory13(driver);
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
     * Testa a seleção do jogo Batalha Naval, o início de uma partida contra o robot
     * e o respetivo cancelamento.
     *
     * @throws InterruptedException se a pausa de visualização for interrompida.
     */
    @Test
    public void testStartAndAbortMatchAgainstRobot() throws InterruptedException {
        userStory13.openHomePage();
        Thread.sleep(1000);

        userStory13.selectBattleshipGame();
        Thread.sleep(1000);

        userStory13.startMatchAgainstRobot();
        Thread.sleep(2000);

        userStory13.clickAbortMatch();
        Thread.sleep(1000);

        userStory13.confirmAbortMatch();
        Thread.sleep(1500);

        assertTrue(userStory13.getCurrentUrl().contains("papergames.io"),
                "A plataforma PaperGames deveria continuar carregada após abortar a partida.");
    }
}