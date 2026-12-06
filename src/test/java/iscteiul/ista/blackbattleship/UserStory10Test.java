package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (caixa-preta) da User Story 10 — Consultar o ranking de jogadores.
 * <p>
 * Cenário gravado no Selenium IDE (TestSuite_122668.side, UserStoryTest10):
 * abrir a página da Batalha Naval e verificar que o ranking mostra, para cada
 * jogador, a posição, o nome, o país e a pontuação. Como os jogadores e os
 * pontos mudam todos os dias, o teste verifica a estrutura e a ordem do
 * ranking e não valores concretos.
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

    /** Abre o Chrome na página da Batalha Naval antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        page = new UserStory10(driver);
        page.open();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Verifica que o ranking tem jogadores e que o primeiro aparece na
     * posição "1.", com nome, bandeira do país e pontuação.
     */
    @Test
    @DisplayName("US10 - O ranking mostra posição, nome, país e pontuação")
    public void rankingShowsPlayerDetails() {
        assertTrue(page.getPlayerCount() > 0, "O ranking devia ter jogadores");

        assertEquals("1.", page.getPosition(0));
        assertFalse(page.getName(0).isEmpty(), "O 1.º jogador devia ter nome");
        assertTrue(page.hasFlag(0), "O 1.º jogador devia ter a bandeira do país");
        assertTrue(page.getScore(0) > 0, "O 1.º jogador devia ter pontuação");
    }

    /**
     * Verifica que o ranking está ordenado da maior para a menor pontuação.
     */
    @Test
    @DisplayName("US10 - O ranking está ordenado por pontuação")
    public void rankingIsSortedByScore() {
        List<Integer> scores = page.getScores();

        for (int i = 1; i < scores.size(); i++) {
            assertTrue(scores.get(i - 1) >= scores.get(i),
                    "A posição " + i + " (" + scores.get(i - 1) + " pontos) devia ter pelo menos "
                            + "tantos pontos como a posição " + (i + 1) + " (" + scores.get(i) + ")");
        }
    }
}
