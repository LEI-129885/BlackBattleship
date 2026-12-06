package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 11:
 * Valida a consulta das regras e instruções do jogo Batalha Naval.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 userStory11;

    /**
     * Inicializa o WebDriver do Chrome e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory11 = new UserStory11(driver);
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
     * Testa a abertura da página do jogo Batalha Naval e a consulta da secção de regras.
     *
     * @throws InterruptedException se a pausa de visualização for interrompida.
     */
    @Test
    public void testConsultRulesAndInstructions() throws InterruptedException {
        userStory11.openPage();
        Thread.sleep(1000);

        userStory11.openRulesSection();
        Thread.sleep(1000);

        assertTrue(userStory11.isRulesSectionDisplayed(),
                "A secção de regras e instruções do jogo deveria estar visível.");
    }
}