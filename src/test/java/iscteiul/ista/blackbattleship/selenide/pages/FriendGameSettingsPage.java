package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object for User Story 19.
 * Provides operations to configure a game with a friend.
 * Uses Selenide and the Page Factory pattern.
 */
public class FriendGameSettingsPage {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//button[.//p[normalize-space()='Do not consent']]")
    private SelenideElement declineCookieButton;

    @FindBy(css = "app-game-landing app-juicy-button:nth-child(1) button button:has(svg[data-icon='gear'])")
    private SelenideElement friendGameSettingsButton;

    @FindBy(xpath = "//button[contains(., 'Custom options')]")
    private SelenideElement customOptionsButton;

    @FindBy(xpath = "//mat-select[.//span[contains(normalize-space(), 'seconds')]]")
    private SelenideElement timePerTurnDropdown;

    @FindBy(css = "mat-select[name='timerTimeoutSelector']")
    private SelenideElement minutesPerPlayerDropdown;

    @FindBy(xpath = "//button[normalize-space()='Save settings']")
    private SelenideElement saveSettingsButton;

    @FindBy(xpath = "//*[contains(normalize-space(), 'Time per turn:')]")
    private SelenideElement settingsSummary;

    /**
     * Opens the Battleship page and handles cookie consent.
     */
    public void openPage() {
        open(URL_BATTLESHIP);
        acceptCookieConsentIfPresent();
    }

    /**
     * Declines cookie consent if displayed.
     */
    public void acceptCookieConsentIfPresent() {
        if (declineCookieButton.exists() && declineCookieButton.isDisplayed()) {
            declineCookieButton.click();
        }
    }

    /**
     * Opens the settings for playing with a friend.
     */
    public void openFriendGameSettings() {
        friendGameSettingsButton.shouldBe(visible).click();
    }

    /**
     * Opens the custom game options.
     */
    public void openCustomOptions() {
        customOptionsButton.shouldBe(visible).click();
    }

    /**
     * Selects a time per turn.
     */
    public void selectTimePerTurn(String time) {
        timePerTurnDropdown.shouldBe(visible).click();
        selectOption(time);
    }

    /**
     * Selects the time allowed per player.
     */
    public void selectMinutesPerPlayer(String time) {
        minutesPerPlayerDropdown.shouldBe(visible).click();
        selectOption(time);
    }

    /**
     * Selects an option from the currently opened dropdown.
     */
    private void selectOption(String option) {
        $x("//mat-option//span[normalize-space()='" + option + "']").shouldBe(visible).click();
    }

    /**
     * Saves the custom game settings.
     */
    public void saveSettings() {
        saveSettingsButton.shouldBe(visible).click();
    }

    /**
     * Reopens the friend-game settings to inspect the saved configuration.
     */
    public void reopenFriendGameSettings() {
        friendGameSettingsButton.shouldBe(visible).click();
        settingsSummary.shouldBe(visible);
    }

    /**
     * Checks whether the saved settings summary contains the expected values.
     */
    public boolean areSavedSettingsDisplayed() {
        String summary = settingsSummary.shouldBe(visible).getText();
        return summary.contains("10 seconds")
                && summary.contains("5 minutes")
                && summary.contains("Random");
    }
}
