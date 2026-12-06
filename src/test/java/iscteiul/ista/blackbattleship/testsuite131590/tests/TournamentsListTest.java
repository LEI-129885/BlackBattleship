package iscteiul.ista.blackbattleship.testsuite131590.tests;

import iscteiul.ista.blackbattleship.testsuite131590.pages.TournamentsListPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação (Selenide) para a User Story 14.
 */
public class TournamentsListTest extends BaseSelenideTest {

    @Test
    @DisplayName("US14 - Aceder à lista de torneios pelo menu lateral")
    public void testAccessTournamentsList() {
        TournamentsListPage tournamentsPage = TournamentsListPage.openHomePage()
                .selectBattleshipGame()
                .openSideMenu()
                .openTournamentsPage();

        assertTrue(tournamentsPage.isTournamentsPageDisplayed(),
                "A secção de torneios ou o aviso de autenticação deveria estar visível.");
    }
}