package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * JUnit tests for User Story 17.
 * Tests whether a player can personalize platform settings.
 */
public class UserStory17Test {

    private WebDriver driver;
    private UserStory17 settingsPage;

    /**
     * Initializes the browser and the Page Object before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        settingsPage = new UserStory17(driver);
    }

    /**
     * Tests whether a player can change the platform settings.
     */
    @Test
    public void testPersonalizePlatformSettings() {
        settingsPage.openPage();
        settingsPage.openSettings();
        // Toggle sound and verify state change
        boolean soundBefore = settingsPage.isSettingEnabled("settings-sound-button");
        settingsPage.toggleSound();
        settingsPage.waitForSettingStateChange("settings-sound-button", soundBefore);
        boolean soundAfter = settingsPage.isSettingEnabled("settings-sound-button");
        assertNotEquals(soundBefore, soundAfter, "The sound setting should change state.");
        // Toggle music and verify state change
        boolean musicBefore = settingsPage.isSettingEnabled("settings-music-button");
        settingsPage.toggleMusic();
        settingsPage.waitForSettingStateChange("settings-music-button", musicBefore);
        boolean musicAfter = settingsPage.isSettingEnabled("settings-music-button");
        assertNotEquals(musicBefore, musicAfter, "The music setting should change state.");
        // Toggle vibration and verify state change
        boolean vibrationBefore = settingsPage.isSettingEnabled("settings-vibrations-button");
        settingsPage.toggleVibration();
        settingsPage.waitForSettingStateChange("settings-vibrations-button", vibrationBefore);
        boolean vibrationAfter = settingsPage.isSettingEnabled("settings-vibrations-button");
        assertNotEquals(vibrationBefore, vibrationAfter, "The vibration setting should change state.");
        // Toggle dark mode and verify state change
        boolean darkModeBefore = settingsPage.isSettingEnabled("settings-dark-mode-button");
        settingsPage.toggleDarkMode();
        settingsPage.waitForSettingStateChange("settings-dark-mode-button", darkModeBefore);
        boolean darkModeAfter = settingsPage.isSettingEnabled("settings-dark-mode-button");
        assertNotEquals(darkModeBefore, darkModeAfter, "The dark mode setting should change state.");
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}