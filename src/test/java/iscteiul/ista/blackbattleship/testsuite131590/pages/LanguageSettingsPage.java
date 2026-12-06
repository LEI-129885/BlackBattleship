package iscteiul.ista.blackbattleship.testsuite131590.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object Class (Selenide + Page Factory) para a User Story 12:
 * Alterar o idioma da interface na plataforma PaperGames.
 */
public class LanguageSettingsPage {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(css = ".fc-consent-root")
    private SelenideElement cookieOverlay;

    @FindBy(xpath = "//span[3]")
    private SelenideElement settingsButton;

    @FindBy(css = ".pg-form > .pg-form-row > label")
    private SelenideElement languageSelectorButton;

    @FindBy(xpath = "//div[contains(@class,'mat-mdc-menu-panel')]//button[not(contains(.,'English'))][1]")
    private SelenideElement newLanguageOption;

    public static LanguageSettingsPage openPage() {
        open(PAGE_URL);
        LanguageSettingsPage pageObject = page(LanguageSettingsPage.class);
        pageObject.acceptCookiesIfPresent();
        return pageObject;
    }

    private void acceptCookiesIfPresent() {
        if (acceptCookiesButton.is(visible, Duration.ofSeconds(4))) {
            acceptCookiesButton.click();
            cookieOverlay.should(disappear, Duration.ofSeconds(5));
        }
    }

    public LanguageSettingsPage openSettingsMenu() {
        settingsButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public LanguageSettingsPage openLanguageSelector() {
        languageSelectorButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public LanguageSettingsPage selectNewLanguage() {
        newLanguageOption.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }
}