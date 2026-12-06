package iscteiul.ista.blackbattleship.testsuite131590.tests;

import iscteiul.ista.blackbattleship.testsuite131590.pages.AbortMatchPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação (Selenide) para a User Story 13.
 */
public class AbortMatchTest extends BaseSelenideTest {

    @Test
    @DisplayName("US13 - Abortar partida contra o robot")
    public void testAbortMatch() {
        AbortMatchPage abortPage = AbortMatchPage.openPage()
                .startMatchVsRobot("Player131590")
                .abortMatch();

        assertTrue(abortPage.isBackToBattleshipLobby(),
                "Após abortar a partida, deveria regressar ao ecrã principal do jogo Batalha Naval.");
    }
}