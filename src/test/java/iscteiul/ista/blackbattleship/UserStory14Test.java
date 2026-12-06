package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 14:
 * Valida o acesso à página da lista de torneios a partir do menu lateral.
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 userStory14;

    /**
     * Inicializa o WebDriver do Chrome e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory14 = new UserStory14(driver);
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
     * Testa a navegação até à página de Batalha Naval, abertura do menu lateral
     * e acesso à lista de torneios.
     *
     * @throws InterruptedException se a pausa de visualização for interrompida.
     */
    @Test
    public void testAccessTournamentsList() throws InterruptedException {
        userStory14.openHomePage();
        Thread.sleep(1000);

        userStory14.selectBattleshipGame();
        Thread.sleep(1000);

        userStory14.openSideMenu();
        Thread.sleep(1000);

        userStory14.openTournamentsPage();
        Thread.sleep(1500);

        assertTrue(userStory14.getCurrentUrl().contains("papergames.io"),
                "A página de torneios na plataforma PaperGames deveria estar carregada.");
    }
}