package iscteiul.ista.blackbattleship.testsuite131590.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object Class (Selenide + Page Factory) para a User Story 15:
 * Aceder à interface de autenticação (Login) através do menu lateral.
 */
public class LoginAccessPage {

    private static final String PAGE_URL = "https://papergames.io/pt-br/batalha-naval";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(xpath = "//span/button/span[3]")
    private SelenideElement sideMenuButton;

    @FindBy(xpath = "//*[self::a or self::button][contains(.,'Entrar')]")
    private SelenideElement loginLink;

    @FindBy(css = "mat-dialog-container, form input")
    private SelenideElement loginFormOrDialog;

    public static LoginAccessPage openPage() {
        Configuration.browserSize = "576x674";
        open(PAGE_URL);
        LoginAccessPage pageObject = page(LoginAccessPage.class);
        pageObject.acceptCookiesIfPresent();
        return pageObject;
    }

    private void acceptCookiesIfPresent() {
        if (acceptCookiesButton.is(visible, Duration.ofSeconds(4))) {
            acceptCookiesButton.click();
        }
    }

    public LoginAccessPage openSideMenu() {
        sideMenuButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public LoginAccessPage openLoginInterface() {
        loginLink.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public boolean isLoginInterfaceDisplayed() {
        String url = WebDriverRunner.url().toLowerCase();
        if (url.contains("login") || url.contains("auth") || url.contains("entrar")) {
            return true;
        }
        return loginFormOrDialog.is(visible, Duration.ofSeconds(6));
    }
}