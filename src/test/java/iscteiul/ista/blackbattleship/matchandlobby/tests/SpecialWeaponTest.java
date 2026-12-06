package iscteiul.ista.blackbattleship.matchandlobby.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.matchandlobby.pages.GamePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

/**
 * Testes de aceitação da User Story 8 — Usar uma arma especial.
 *
 * @author Beatriz Afonso (122668)
 */
@Story("US8 — Usar uma arma especial")
public class SpecialWeaponTest extends BaseTest {

    /**
     * Seleciona a bomba, dispara sobre a célula (4, 4) e verifica que a bomba
     * ficou selecionada e que o número de bombas desceu de 2 para 1.
     */
    @Test
    @DisplayName("US8 — Usar a bomba gasta uma bomba")
    @Description("Seleciona a bomba, dispara e verifica que o contador de bombas passa de 2 para 1.")
    public void usingBombDecreasesCount() {
        GamePage game = lobby.playVsRobot(NICKNAME);
        game.attackHeader().shouldBe(visible);
        game.bombBadge().shouldHave(exactText("2"));

        game.selectBomb();
        game.bombButton().shouldHave(cssClass("is-selected"));

        game.attack(4, 4);

        game.bombBadge().shouldHave(exactText("1"));
    }
}
