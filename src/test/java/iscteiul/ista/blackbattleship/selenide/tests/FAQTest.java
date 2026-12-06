package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.FAQPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Selenide tests for User Story 16.
 * Tests whether a player can access the Battleship FAQ section.
 */
@Feature("Battleship")
@Story("User Story 16 - Consult FAQ")
public class FAQTest {

    private FAQPage faqPage;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );
    }

    @BeforeEach
    public void setUp() {
        faqPage = open("https://papergames.io/en/battleship", FAQPage.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @DisplayName("US16 - Consult the Battleship FAQ")
    public void testConsultFAQ() {
        faqPage.openPage();
        faqPage.scrollToFAQ();
        assertTrue(faqPage.isFAQDisplayed(), "The FAQ section should be displayed."
        );
    }
}
