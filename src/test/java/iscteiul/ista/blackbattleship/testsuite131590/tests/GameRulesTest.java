package iscteiul.ista.blackbattleship.testsuite131590.tests;

import iscteiul.ista.blackbattleship.testsuite131590.pages.GameRulesPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação (Selenide) para a User Story 11.
 */
public class GameRulesTest extends BaseSelenideTest {

    @Test
    @DisplayName("US11 - Consultar regras do jogo Batalha Naval")
    public void testOpenGameRules() {
        GameRulesPage rulesPage = GameRulesPage.openPage()
                .openRulesSection();

        assertTrue(rulesPage.isRulesSectionDisplayed(),
                "A secção de regras do jogo deveria estar visível.");
    }
}