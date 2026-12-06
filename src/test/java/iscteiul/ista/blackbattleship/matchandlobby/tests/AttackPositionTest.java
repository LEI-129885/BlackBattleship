package iscteiul.ista.blackbattleship.matchandlobby.tests;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.matchandlobby.pages.GamePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;

/**
 * Testes de aceitação da User Story 7 — Atacar uma posição do tabuleiro adversário.
 *
 * @author Beatriz Afonso (122668)
 */
@Story("US7 — Atacar uma posição do tabuleiro adversário")
public class AttackPositionTest extends BaseTest {

    /**
     * Dispara sobre a célula do canto superior esquerdo e verifica que esta
     * fica marcada. Como os barcos do robot estão em posições aleatórias, o
     * teste não verifica se foi água ou acerto, apenas que o conteúdo da
     * célula mudou (o site acrescenta lá dentro a marca do tiro).
     */
    @Test
    @DisplayName("US7 — A célula atacada fica marcada")
    @Description("Dispara sobre a célula (0, 0) do adversário e verifica que esta fica marcada como água ou acerto.")
    public void attackedCellIsMarked() {
        GamePage game = lobby.playVsRobot(NICKNAME);
        game.attackHeader().shouldBe(visible);

        SelenideElement cell = game.opponentCell(0, 0);
        String before = cell.innerHtml();

        game.attack(0, 0);

        cell.shouldNotHave(attribute("innerHTML", before));
    }
}
