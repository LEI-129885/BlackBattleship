package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.SettingsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@Feature("Battleship")
@Story("User Story 17 - Personalize platform settings")
public class SettingsTest {

    private SettingsPage settingsPage;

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
        settingsPage = open("https://papergames.io/en/battleship", SettingsPage.class);
        settingsPage.acceptCookieConsentIfPresent();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @DisplayName("US17 - Personalize platform settings")
    public void testPersonalizePlatformSettings() {
        settingsPage.openSettings();
        boolean soundBefore = settingsPage.isSoundEnabled();
        settingsPage.toggleSound();
        settingsPage.waitForSoundStateChange(soundBefore);
        boolean soundAfter = settingsPage.isSoundEnabled();
        assertNotEquals(soundBefore, soundAfter, "The sound setting should change state.");
        boolean musicBefore = settingsPage.isMusicEnabled();
        settingsPage.toggleMusic();
        settingsPage.waitForMusicStateChange(musicBefore);
        boolean musicAfter = settingsPage.isMusicEnabled();
        assertNotEquals(musicBefore, musicAfter, "The music setting should change state.");
        boolean vibrationBefore = settingsPage.isVibrationEnabled();
        settingsPage.toggleVibration();
        settingsPage.waitForVibrationStateChange(vibrationBefore);
        boolean vibrationAfter = settingsPage.isVibrationEnabled();
        assertNotEquals(vibrationBefore, vibrationAfter, "The vibration setting should change state.");
        boolean darkModeBefore = settingsPage.isDarkModeEnabled();
        settingsPage.toggleDarkMode();
        settingsPage.waitForDarkModeStateChange(darkModeBefore);
        boolean darkModeAfter = settingsPage.isDarkModeEnabled();
        assertNotEquals(darkModeBefore, darkModeAfter, "The dark mode setting should change state."
        );
    }
}
