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
 * Page Object Class (Selenide + Page Factory) para a User Story 14:
 * Aceder à secção de torneios através do menu lateral de navegação.
 */
public class TournamentsListPage {

    private static final String PAGE_URL = "https://papergames.io/pt-br/";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGameCard;

    @FindBy(xpath = "//span/button/span[3]")
    private SelenideElement sideMenuButton;

    @FindBy(xpath = "//*[self::a or self::button][contains(.,'Meus torneios')]")
    private SelenideElement myTournamentsLink;

    @FindBy(xpath = "//*[self::h1 or self::h2 or self::h3 or self::p][contains(.,'Você não está autenticado')]")
    private SelenideElement unauthenticatedNotice;

    public static TournamentsListPage openHomePage() {
        Configuration.browserSize = "576x674";
        open(PAGE_URL);
        TournamentsListPage pageObject = page(TournamentsListPage.class);
        pageObject.acceptCookiesIfPresent();
        return pageObject;
    }

    private void acceptCookiesIfPresent() {
        if (acceptCookiesButton.is(visible, Duration.ofSeconds(4))) {
            acceptCookiesButton.click();
        }
    }

    public TournamentsListPage selectBattleshipGame() {
        battleshipGameCard.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public TournamentsListPage openSideMenu() {
        sideMenuButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public TournamentsListPage openTournamentsPage() {
        myTournamentsLink.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    public boolean isTournamentsPageDisplayed() {
        String url = WebDriverRunner.url().toLowerCase();
        if (url.contains("tournament") || url.contains("torneio")) {
            return true;
        }
        return unauthenticatedNotice.is(visible, Duration.ofSeconds(6));
    }
}