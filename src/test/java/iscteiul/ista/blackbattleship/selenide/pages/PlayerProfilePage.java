package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object for User Story 18.
 * Provides operations to view a player's profile.
 * Uses Selenide and the Page Factory pattern.
 */
public class PlayerProfilePage {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//button[.//p[normalize-space()='Do not consent']]")
    private SelenideElement declineCookieButton;

    @FindBy(css = ".item:nth-child(1) .text-truncate")
    private SelenideElement firstPlayerName;

    @FindBy(xpath = "//header[.//h1 and .//img[@alt='avatar image'] and .//button[@aria-label='Close']]")
    private SelenideElement profilePanel;

    /**
     * Opens the Battleship page.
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
     * Opens the first player's profile.
     */
    public void openPlayerProfile() {
        firstPlayerName.shouldBe(visible).click();
        profilePanel.shouldBe(visible);
    }

    /**
     * Checks whether the player's profile panel is displayed.
     */
    public boolean isProfileDisplayed() {
        return profilePanel.shouldBe(visible).isDisplayed();
    }
}
