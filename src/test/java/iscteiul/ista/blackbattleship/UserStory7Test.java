package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (caixa-preta) da User Story 7 —
 * Atacar uma posição do tabuleiro adversário.
 * <p>
 * Cenário gravado no Selenium IDE (TestSuite_122668.side, UserStoryTest7):
 * iniciar uma partida contra o robot, disparar sobre uma célula do tabuleiro
 * do adversário e verificar que a célula ficou marcada. Como a posição dos
 * barcos do robot é aleatória, o teste não verifica se foi água ou acerto,
 * apenas que a célula mudou de estado.
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 page;

    /** Abre o Chrome na página da Batalha Naval e inicia uma partida contra o robot. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        page = new UserStory7(driver);
        page.open();
        page.startGameVsRobot("teste");
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Dispara sobre a célula do canto superior esquerdo (linha 0, coluna 0)
     * e verifica que esta deixa de estar por atacar (fica água ou acerto).
     */
    @Test
    @DisplayName("US7 - Atacar uma posição do tabuleiro adversário")
    public void attackOpponentCell() {
        assertTrue(page.isPlayerTurn(), "Devia ser a vez do jogador atacar");

        String before = page.getCellState(0, 0);
        page.attackCell(0, 0);

        assertTrue(page.waitForCellToChange(0, 0, before),
                "A célula atacada devia ficar marcada");
        assertNotEquals(before, page.getCellState(0, 0));
    }
}
