package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.FriendGameSettingsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Battleship")
@Story("User Story 19 - Configure a game with a friend")
public class FriendGameSettingsTest {

    private FriendGameSettingsPage settingsPage;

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
        settingsPage = open("https://papergames.io/en/battleship", FriendGameSettingsPage.class);
        settingsPage.acceptCookieConsentIfPresent();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @DisplayName("US19 - Configure a game with a friend")
    public void testConfigureGameWithFriend() {
        settingsPage.openFriendGameSettings();
        settingsPage.openCustomOptions();
        settingsPage.selectTimePerTurn("10 seconds");
        settingsPage.selectMinutesPerPlayer("5 minutes");
        settingsPage.saveSettings();
        settingsPage.reopenFriendGameSettings();
        assertTrue(settingsPage.areSavedSettingsDisplayed(), "The saved game settings should show 10 seconds per turn, 5 minutes per player and Random as the first player.");
    }
}
