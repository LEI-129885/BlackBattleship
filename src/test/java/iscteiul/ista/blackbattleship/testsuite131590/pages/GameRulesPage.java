package iscteiul.ista.blackbattleship.testsuite131590.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object Class (Selenide + Page Factory) para a User Story 11:
 * Consultar a secção de regras do jogo Batalha Naval.
 */
public class GameRulesPage {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(css = ".cms-content > h2:nth-child(2)")
    private SelenideElement rulesSectionHeading;

    public static GameRulesPage openPage() {
        open(PAGE_URL);
        GameRulesPage pageObject = page(GameRulesPage.class);
        pageObject.acceptCookiesIfPresent();
        return pageObject;
    }

    private void acceptCookiesIfPresent() {
        if (acceptCookiesButton.is(visible, Duration.ofSeconds(4))) {
            acceptCookiesButton.click();
        }
    }

    public GameRulesPage openRulesSection() {
        rulesSectionHeading.scrollTo();
        return this;
    }

    public boolean isRulesSectionDisplayed() {
        return rulesSectionHeading.shouldBe(visible).isDisplayed();
    }
}