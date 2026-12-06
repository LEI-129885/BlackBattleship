package iscteiul.ista.blackbattleship.testsuite131590.tests;

import iscteiul.ista.blackbattleship.testsuite131590.pages.LanguageSettingsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Teste de aceitação (Selenide) para a User Story 12.
 */
public class LanguageSettingsTest extends BaseSelenideTest {

    @Test
    @DisplayName("US12 - Alterar idioma da interface")
    public void testChangeInterfaceLanguage() {
        LanguageSettingsPage languagePage = LanguageSettingsPage.openPage();
        String initialUrl = languagePage.getCurrentUrl();

        languagePage
                .openSettingsMenu()
                .openLanguageSelector()
                .selectNewLanguage();

        sleep(1500);
        String updatedUrl = languagePage.getCurrentUrl();

        assertNotEquals(initialUrl, updatedUrl,
                "O URL deveria ter mudado após a alteração do idioma da interface.");
    }
}