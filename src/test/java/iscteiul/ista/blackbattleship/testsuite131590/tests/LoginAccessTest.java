package iscteiul.ista.blackbattleship.testsuite131590.tests;

import iscteiul.ista.blackbattleship.testsuite131590.pages.LoginAccessPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação (Selenide) para a User Story 15.
 */
public class LoginAccessTest extends BaseSelenideTest {

    @Test
    @DisplayName("US15 - Aceder à página ou diálogo de autenticação")
    public void testAccessLogin() {
        LoginAccessPage loginPage = LoginAccessPage.openPage()
                .openSideMenu()
                .openLoginInterface();

        assertTrue(loginPage.isLoginInterfaceDisplayed(),
                "A página ou formulário de login deveria estar visível após clicar em Entrar.");
    }
}