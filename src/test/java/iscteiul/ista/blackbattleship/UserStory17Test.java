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
        boolean soundBefore = settingsPage.isSoundEnabled();
        settingsPage.toggleSound();
        settingsPage.waitForSoundStateChange(soundBefore);
        boolean soundAfter = settingsPage.isSoundEnabled();
        assertNotEquals(soundBefore, soundAfter, "The sound setting should change state.");
        // Toggle music and verify state change
        boolean musicBefore = settingsPage.isMusicEnabled();
        settingsPage.toggleMusic();
        settingsPage.waitForMusicStateChange(musicBefore);
        boolean musicAfter = settingsPage.isMusicEnabled();
        assertNotEquals(musicBefore, musicAfter, "The music setting should change state.");
        // Toggle vibration and verify state change
        boolean vibrationBefore = settingsPage.isVibrationEnabled();
        settingsPage.toggleVibration();
        settingsPage.waitForVibrationStateChange(vibrationBefore);
        boolean vibrationAfter = settingsPage.isVibrationEnabled();
        assertNotEquals(vibrationBefore, vibrationAfter, "The vibration setting should change state.");
        // Toggle dark mode and verify state change
        boolean darkModeBefore = settingsPage.isDarkModeEnabled();
        settingsPage.toggleDarkMode();
        settingsPage.waitForDarkModeStateChange(darkModeBefore);
        boolean darkModeAfter = settingsPage.isDarkModeEnabled();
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