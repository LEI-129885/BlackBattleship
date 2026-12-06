package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object for User Story 17.
 * Provides operations to personalize the platform settings.
 * Uses Selenide and the Page Factory pattern.
 */
public class SettingsPage {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    @FindBy(css = "app-settings-menu > button")
    private SelenideElement settingsButton;

    @FindBy(xpath = "//button[.//p[normalize-space()='Do not consent']]")
    private SelenideElement declineCookieButton;

    @FindBy(css = "#settings-sound-button .mdc-switch__icons")
    private SelenideElement soundButton;

    @FindBy(css = "#settings-music-button .mdc-switch__icons")
    private SelenideElement musicButton;

    @FindBy(css = "#settings-vibrations-button .mdc-switch__icons")
    private SelenideElement vibrationButton;

    @FindBy(css = "#settings-dark-mode-button .mdc-switch__icons")
    private SelenideElement darkModeButton;

    @FindBy(id = "settings-sound-button")
    private SelenideElement soundSwitch;

    @FindBy(id = "settings-music-button")
    private SelenideElement musicSwitch;

    @FindBy(id = "settings-vibrations-button")
    private SelenideElement vibrationSwitch;

    @FindBy(id = "settings-dark-mode-button")
    private SelenideElement darkModeSwitch;

    /**
     * Opens the Battleship page and handles cookie consent if displayed.
     */
    public void openPage() {
        open(URL_BATTLESHIP);
        acceptCookieConsentIfPresent();
    }

    /**
     * Declines cookie consent if the consent button is displayed.
     */
    public void acceptCookieConsentIfPresent() {
        if (declineCookieButton.exists() && declineCookieButton.isDisplayed()) {
            declineCookieButton.click();
        }
    }

    /**
     * Opens the platform settings menu.
     */
    public void openSettings() {
        settingsButton.shouldBe(visible).click();
    }

    /**
     * Returns whether the sound setting is enabled.
     */
    public boolean isSoundEnabled() {
        return isEnabled(soundSwitch);
    }

    /**
     * Returns whether the music setting is enabled.
     */
    public boolean isMusicEnabled() {
        return isEnabled(musicSwitch);
    }

    /**
     * Returns whether the vibration setting is enabled.
     */
    public boolean isVibrationEnabled() {
        return isEnabled(vibrationSwitch);
    }

    /**
     * Returns whether dark mode is enabled.
     */
    public boolean isDarkModeEnabled() {
        return isEnabled(darkModeSwitch);
    }

    /**
     * Toggles the sound setting.
     */
    public void toggleSound() {
        toggleSetting(soundButton);
    }

    /**
     * Toggles the music setting.
     */
    public void toggleMusic() {
        toggleSetting(musicButton);
    }

    /**
     * Toggles the vibration setting.
     */
    public void toggleVibration() {
        toggleSetting(vibrationButton);
    }

    /**
     * Toggles the dark mode setting.
     */
    public void toggleDarkMode() {
        toggleSetting(darkModeButton);
    }

    private boolean isEnabled(SelenideElement setting) {
        setting.shouldBe(visible);
        return "true".equals(setting.getAttribute("aria-checked"));
    }

    private void toggleSetting(SelenideElement setting) {
        setting.shouldBe(visible).click();
    }

    private void waitForStateChange(SelenideElement setting, boolean previousState) {
        setting.shouldHave(attribute("aria-checked", String.valueOf(!previousState)));
    }

    /**
     * Waits until the sound setting changes state.
     */
    public void waitForSoundStateChange(boolean previousState) {
        waitForStateChange(soundSwitch, previousState);
    }

    /**
     * Waits until the music setting changes state.
     */
    public void waitForMusicStateChange(boolean previousState) {
        waitForStateChange(musicSwitch, previousState);
    }

    /**
     * Waits until the vibration setting changes state.
     */
    public void waitForVibrationStateChange(boolean previousState) {
        waitForStateChange(vibrationSwitch, previousState);
    }

    /**
     * Waits until dark mode changes state.
     */
    public void waitForDarkModeStateChange(boolean previousState) {
        waitForStateChange(darkModeSwitch, previousState);
    }
}
