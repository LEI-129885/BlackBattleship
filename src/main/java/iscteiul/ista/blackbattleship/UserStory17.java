package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for User Story 17.
 * Allows the player to personalize platform settings.
 */
public class UserStory17 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By settingsButton = By.cssSelector("app-settings-menu > button");
    private final By soundButton = By.cssSelector("#settings-sound-button .mdc-switch__icons");
    private final By musicButton = By.cssSelector("#settings-music-button .mdc-switch__icons");
    private final By vibrationButton = By.cssSelector("#settings-vibrations-button .mdc-switch__icons");
    private final By darkModeButton = By.cssSelector("#settings-dark-mode-button .mdc-switch__icons");

    /**
     * Constructor of the UserStory17 page object.
     *
     * @param driver the Selenium WebDriver
     */
    public UserStory17(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the Battleship homepage.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
        declineCookieConsentIfPresent();
    }

    /**
     * Opens the platform settings panel.
     */
    public void openSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(settingsButton)).click();
        pauseBetweenActions();
    }

    /**
     * Declines cookie consent if the popup is displayed.
     */
    private void declineCookieConsentIfPresent() {
        By declineButton = By.xpath("//button[.//p[normalize-space()='Do not consent']]");
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.elementToBeClickable(declineButton)).click();
        } catch (org.openqa.selenium.TimeoutException e) {
            // Cookie consent popup was not displayed
        }
    }

    /**
     * Changes the state of the sound setting.
     */
    public void toggleSound() {
        toggleSetting(soundButton);
    }

    /**
     * Changes the state of the music setting.
     */
    public void toggleMusic() {
        toggleSetting(musicButton);
    }

    /**
     * Changes the state of the vibration setting.
     */
    public void toggleVibration() {
        toggleSetting(vibrationButton);
    }

    /**
     * Changes the state of the dark mode setting.
     */
    public void toggleDarkMode() {
        toggleSetting(darkModeButton);
    }

    /**
     * Clicks a setting and waits for its state to change.
     *
     * @param locator locator of the setting switch
     */
    private void toggleSetting(By locator) {
        WebElement setting = wait.until(ExpectedConditions.elementToBeClickable(locator));
        setting.click();
        pauseBetweenActions();
    }

    /**
     * Returns whether a setting is enabled.
     *
     * @param settingId ID of the setting button
     * @return true if the setting is enabled
     */
    private boolean isSettingEnabled(String settingId) {
        By switchLocator = By.id(settingId);
        WebElement setting = wait.until(ExpectedConditions.presenceOfElementLocated(switchLocator));
        return "true".equals(setting.getAttribute("aria-checked"));
    }

    /**
     * Waits until a setting changes its state.
     *
     * @param settingId ID of the setting button
     * @param previousState previous state of the setting
     */
    private void waitForSettingStateChange(String settingId, boolean previousState) {
        By switchLocator = By.id(settingId);
        wait.until(driver -> {
            WebElement setting = driver.findElement(switchLocator);
            boolean currentState = "true".equals(setting.getAttribute("aria-checked"));
            return currentState != previousState;
        });
    }

    /**
     * Pauses briefly to make interactions more similar to human usage.
     */
    private void pauseBetweenActions() {
        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Execution was interrupted.", e);
        }
    }

    public boolean isSoundEnabled() {
        return isSettingEnabled("settings-sound-button");
    }

    public boolean isMusicEnabled() {
        return isSettingEnabled("settings-music-button");
    }

    public boolean isVibrationEnabled() {
        return isSettingEnabled("settings-vibrations-button");
    }

    public boolean isDarkModeEnabled() {
        return isSettingEnabled("settings-dark-mode-button");
    }

    public void waitForSoundStateChange(boolean previousState) {
        waitForSettingStateChange("settings-sound-button", previousState);
    }

    public void waitForMusicStateChange(boolean previousState) {
        waitForSettingStateChange("settings-music-button", previousState);
    }

    public void waitForVibrationStateChange(boolean previousState) {
        waitForSettingStateChange("settings-vibrations-button", previousState);
    }

    public void waitForDarkModeStateChange(boolean previousState) {
        waitForSettingStateChange("settings-dark-mode-button", previousState);
    }
}