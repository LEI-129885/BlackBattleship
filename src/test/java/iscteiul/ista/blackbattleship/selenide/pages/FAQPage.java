package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object for User Story 16.
 * Provides operations to access and consult the Battleship FAQ section.
 * Uses Selenide and the Page Factory pattern.
 */
public class FAQPage {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//*[normalize-space()='Frequently asked questions']")
    private SelenideElement faqHeading;

    @FindBy(xpath = "//button[.//p[normalize-space()='Do not consent']]")
    private SelenideElement declineCookieButton;

    /**
     * Opens the Battleship homepage and handles cookie consent if displayed.
     */
    public void openPage() {
        open(URL_BATTLESHIP);
        acceptCookieConsentIfPresent();
        faqHeading.shouldBe(visible);
    }

    /**
     * Declines cookie consent if the consent button is present.
     */
    public void acceptCookieConsentIfPresent() {
        if (declineCookieButton.exists() && declineCookieButton.isDisplayed()) {
            declineCookieButton.click();
        }
    }

    /**
     * Scrolls to the FAQ heading.
     */
    public void scrollToFAQ() {
        faqHeading.shouldBe(visible);
        executeJavaScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                faqHeading
        );
        faqHeading.shouldBe(visible);
    }

    /**
     * Checks whether the FAQ heading is displayed.
     */
    public boolean isFAQDisplayed() {
        return faqHeading.shouldBe(visible).isDisplayed();
    }
}
