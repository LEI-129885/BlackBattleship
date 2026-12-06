package iscteiul.ista.blackbattleship.matchandlobby.tests;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.matchText;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da User Story 10 — Consultar o ranking de jogadores.
 * <p>
 * Como os jogadores e as pontuações mudam todos os dias, os testes verificam
 * a estrutura e a ordem do ranking e não valores concretos.
 *
 * @author Beatriz Afonso (122668)
 */
@Story("US10 — Consultar o ranking de jogadores")
public class RankingTest extends BaseTest {

    /**
     * Verifica que o primeiro jogador do ranking aparece na posição "1.",
     * com nome, bandeira do país e pontuação.
     */
    @Test
    @DisplayName("US10 — O ranking mostra posição, nome, país e pontuação")
    @Description("Verifica que o 1.º jogador do ranking tem posição, nome, bandeira e pontuação.")
    public void rankingShowsPlayerDetails() {
        SelenideElement first = lobby.rankingRow(0);

        first.$("td").shouldHave(exactText("1."));
        first.$("span.player-name").shouldHave(attributeMatching("title", ".+"));
        first.$("span.flag").should(exist);
        first.$("td.text-end").shouldHave(matchText("^\\d+$"));
    }

    /**
     * Verifica que o ranking está ordenado da maior para a menor pontuação.
     */
    @Test
    @DisplayName("US10 — O ranking está ordenado por pontuação")
    @Description("Verifica que cada jogador tem pelo menos tantos pontos como o seguinte.")
    public void rankingIsSortedByScore() {
        List<Integer> scores = lobby.rankingScores();

        for (int i = 1; i < scores.size(); i++) {
            assertTrue(scores.get(i - 1) >= scores.get(i),
                    "A posição " + i + " (" + scores.get(i - 1) + " pontos) devia ter pelo menos "
                            + "tantos pontos como a posição " + (i + 1) + " (" + scores.get(i) + ")");
        }
    }
}
