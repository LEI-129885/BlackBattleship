package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 12:
 * Alterar o idioma da interface na plataforma PaperGames a partir da página de Batalha Naval.
 */
public class UserStory12 {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador do botão de consentimento do banner de cookies. */
    private final By acceptCookiesButton = By.cssSelector(".fc-cta-consent");

    /** Localizador do contentor principal do banner de cookies. */
    private final By cookieOverlay = By.cssSelector(".fc-consent-root");

    /** Localizador do botão para abrir o menu de definições da plataforma. */
    private final By settingsButton = By.xpath("//span[3]");

    /** Localizador do seletor de idiomas dentro do diálogo de definições. */
    private final By languageSelector = By.cssSelector(".pg-form > .pg-form-row > label");

    /** Localizador da segunda opção de idioma no menu pendente. */
    private final By secondLanguageOption = By.xpath(
            "//div[contains(@class,'mat-mdc-menu-panel')]//button[not(contains(.,'English'))][1]"
    );
    /**
     * Construtor da classe Page Object para a User Story 12.
     *
     * @param driver instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página do jogo Batalha Naval, define a dimensão da janela do browser
     * e fecha o banner de cookies caso este seja apresentado.
     */
    public void openPage() {
        driver.get(PAGE_URL);
        driver.manage().window().setSize(new Dimension(1295, 695));
        acceptCookiesIfPresent();
    }

    /**
     * Fecha o banner de consentimento de cookies e aguarda que o overlay desapareça.
     */
    private void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton)).click();
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(cookieOverlay));
        } catch (TimeoutException ignored) {
            // O banner de cookies não apareceu; continua normalmente.
        }
    }

    /**
     * Clica num elemento de forma segura, recorrendo a JavaScript caso algum overlay intercetar o clique.
     *
     * @param locator localizador do elemento a clicar.
     */
    private void safeClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Abre o menu de definições da plataforma.
     */
    public void openSettingsMenu() {
        safeClick(settingsButton);
    }

    /**
     * Abre o seletor de idiomas nas definições.
     */
    public void openLanguageSelector() {
        safeClick(languageSelector);
    }

    /**
     * Seleciona o novo idioma da interface na lista de opções.
     */
    public void selectNewLanguage() {
        safeClick(secondLanguageOption);
    }

    /**
     * Devolve o URL atual da página para validação após a alteração do idioma.
     *
     * @return string com o URL atual do browser.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}