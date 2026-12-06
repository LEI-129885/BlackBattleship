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
 * Testes de aceitação (caixa-preta) da User Story 6 —
 * Configurar uma partida contra o robot.
 * <p>
 * Cenário gravado no Selenium IDE (TestSuite_122668.side, UserStoryTest6):
 * abrir as definições de "Play vs robot", escolher opções personalizadas
 * (30 segundos por jogada e 5 minutos por jogador), guardar, iniciar a
 * partida e verificar que as definições foram aplicadas.
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /** Abre o Chrome na página da Batalha Naval antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        page = new UserStory6(driver);
        page.open();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Configura uma partida contra o robot com 30 segundos por jogada e
     * 5 minutos por jogador, e verifica que a partida começa contra o
     * Paper Man com o relógio do jogador nos 5 minutos (e não nos 3 por defeito).
     */
    @Test
    @DisplayName("US6 - Configurar uma partida contra o robot")
    public void configureGameVsRobot() {
        page.openRobotSettings();
        page.chooseCustomOptions();
        page.selectTimePerTurn("30 seconds");
        page.selectMinutesPerPlayer("5 minutes");
        page.saveSettings();

        page.playVsRobot();
        page.enterNickname("teste");

        assertEquals("Paper Man", page.getOpponentName());

        String time = page.getPlayerTime();
        assertTrue(time.startsWith("04:") || time.startsWith("05:"),
                "O relógio devia começar nos 5 minutos, mas mostra " + time);
    }
}
