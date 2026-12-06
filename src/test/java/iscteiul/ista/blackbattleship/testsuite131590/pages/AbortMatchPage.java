package iscteiul.ista.blackbattleship.testsuite131590.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.Condition.enabled;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object Class (Selenide + Page Factory) para a User Story 13:
 * Iniciar uma partida contra o robot, abortar e regressar ao ecrã principal.
 */
public class AbortMatchPage {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(css = ".fc-consent-root")
    private SelenideElement cookieOverlay;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "mat-dialog-container input")
    private SelenideElement guestNicknameInput;

    @FindBy(css = "mat-dialog-container button[type='submit'], mat-dialog-container .btn-primary")
    private SelenideElement guestContinueButton;

    @FindBy(xpath = "//button[contains(.,'Abort') or contains(.,'Abortar') or contains(.,'Leave') or contains(.,'Sair') or contains(.,'Cancel') or contains(.,'Cancelar')]")
    private SelenideElement abortMatchButton;

    @FindBy(css = ".btn-danger")
    private SelenideElement confirmAbortButton;

    public static AbortMatchPage openPage() {
        open(PAGE_URL);
        AbortMatchPage pageObject = page(AbortMatchPage.class);
        pageObject.acceptCookiesIfPresent();
        return pageObject;
    }

    private void acceptCookiesIfPresent() {
        if (acceptCookiesButton.is(visible, Duration.ofSeconds(4))) {
            acceptCookiesButton.click();
            cookieOverlay.should(disappear, Duration.ofSeconds(5));
        }
    }

    public AbortMatchPage startMatchVsRobot(String nickname) {
        playVsRobotButton.shouldBe(visible, enabled).click();
        if (guestNicknameInput.is(visible, Duration.ofSeconds(6))) {
            guestNicknameInput.setValue(nickname);
            guestContinueButton.shouldBe(visible, enabled).click();
            guestNicknameInput.should(disappear, Duration.ofSeconds(6));
        }
        return this;
    }

    public AbortMatchPage abortMatch() {
        abortMatchButton.shouldBe(visible, Duration.ofSeconds(15)).click(ClickOptions.usingJavaScript());
        if (confirmAbortButton.is(visible, Duration.ofSeconds(5))) {
            confirmAbortButton.click(ClickOptions.usingJavaScript());
            confirmAbortButton.should(disappear, Duration.ofSeconds(5));
        }
        return this;
    }

    public boolean isBackToBattleshipLobby() {
        return playVsRobotButton.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
    }
}