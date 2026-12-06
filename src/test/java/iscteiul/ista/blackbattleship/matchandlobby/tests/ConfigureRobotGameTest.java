package iscteiul.ista.blackbattleship.matchandlobby.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.matchandlobby.pages.GamePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;

/**
 * Testes de aceitação da User Story 6 — Configurar uma partida contra o robot.
 *
 * @author Beatriz Afonso (122668)
 */
@Story("US6 — Configurar uma partida contra o robot")
public class ConfigureRobotGameTest extends BaseTest {

    /**
     * Configura 30 segundos por jogada e 5 minutos por jogador e verifica que
     * a partida começa contra o Paper Man com o relógio nos 5 minutos
     * (e não nos 3 minutos por defeito).
     */
    @Test
    @DisplayName("US6 — A partida começa com o tempo configurado")
    @Description("Configura 30 s por jogada e 5 min por jogador e verifica que o relógio começa nos 5 minutos.")
    public void gameStartsWithConfiguredTime() {
        GamePage game = lobby.openRobotSettings()
                .chooseCustomOptions()
                .selectTimePerTurn("30 seconds")
                .selectMinutesPerPlayer("5 minutes")
                .save()
                .playVsRobot(NICKNAME);

        game.robotName().shouldHave(text("Paper Man"));
        game.playerTimer().shouldHave(matchText("^\\s*0[45]"));
    }
}
