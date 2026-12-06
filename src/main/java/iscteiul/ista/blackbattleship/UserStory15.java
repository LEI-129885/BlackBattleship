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
 * Page Object Class para a User Story 15:
 * Aceder à página/formulário de autenticação (Login) na plataforma PaperGames.
 */
public class UserStory15 {

    private static final String PAGE_URL = "https://papergames.io/pt-br/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador do botão de consentimento do banner de cookies. */
    private final By acceptCookiesButton = By.cssSelector(".fc-cta-consent");

    /** Localizador do contentor principal do banner de cookies. */
    private final By cookieOverlay = By.cssSelector(".fc-consent-root");

    /** Localizador do botão para aceder à página de autenticação ("Entrar"). */
    private final By loginButton = By.cssSelector(".btn-outline-dark");

    /**
     * Construtor da classe Page Object para a User Story 15.
     *
     * @param driver instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página inicial da plataforma PaperGames, define a dimensão da janela
     * e fecha o banner de cookies caso este seja apresentado.
     */
    public void openHomePage() {
        driver.get(PAGE_URL);
        driver.manage().window().setSize(new Dimension(1280, 800));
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
     * Clica no botão para aceder à página/formulário de autenticação.
     */
    public void openLoginPage() {
        safeClick(loginButton);
    }

    /**
     * Devolve o URL atual do browser.
     *
     * @return string com o URL atual.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Verifica se a página ou o formulário/diálogo de autenticação foi apresentado.
     *
     * @return {@code true} se o URL corresponder à autenticação ou se o diálogo/formulário de login estiver visível.
     */
    public boolean isLoginInterfaceDisplayed() {
        try {
            return wait.until(d -> {
                String url = d.getCurrentUrl().toLowerCase();
                if (url.contains("login") || url.contains("auth") || url.contains("entrar")) {
                    return true;
                }
                return !d.findElements(By.cssSelector("mat-dialog-container, form input")).isEmpty();
            });
        } catch (TimeoutException e) {
            return false;
        }
    }
}