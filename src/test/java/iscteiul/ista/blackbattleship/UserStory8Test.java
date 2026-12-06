package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (caixa-preta) da User Story 8 — Usar uma arma especial.
 * <p>
 * Cenário gravado no Selenium IDE (TestSuite_122668.side, UserStoryTest8):
 * iniciar uma partida contra o robot, selecionar a bomba, disparar sobre uma
 * célula do tabuleiro do adversário e verificar que o número de bombas
 * disponíveis desceu de 2 para 1.
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory8Test {

    private WebDriver driver;
    private UserStory8 page;

    /** Abre o Chrome na página da Batalha Naval e inicia uma partida contra o robot. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        page = new UserStory8(driver);
        page.open();
        page.startGameVsRobot("teste");
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Seleciona a bomba, dispara sobre a célula da linha 4, coluna 4, e
     * verifica que a bomba ficou selecionada e que passou a haver menos uma.
     */
    @Test
    @DisplayName("US8 - Usar uma arma especial")
    public void useSpecialWeapon() {
        assertTrue(page.isPlayerTurn(), "Devia ser a vez do jogador atacar");
        assertEquals(2, page.getBombCount(), "A partida devia começar com 2 bombas");

        page.selectBomb();
        assertTrue(page.isBombSelected(), "A bomba devia ficar selecionada");

        page.attackCell(4, 4);

        assertTrue(page.waitForBombCount(1), "Depois de usar a bomba devia restar 1");
    }
}
