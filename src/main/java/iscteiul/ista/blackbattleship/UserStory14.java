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
 * Page Object Class para a User Story 14:
 * Aceder à página da lista de torneios através do menu lateral de navegação.
 */
public class UserStory14 {

    private static final String PAGE_URL = "https://papergames.io/pt-br/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador do botão de consentimento do banner de cookies. */
    private final By acceptCookiesButton = By.cssSelector(".fc-cta-consent");

    /** Localizador do contentor principal do banner de cookies. */
    private final By cookieOverlay = By.cssSelector(".fc-consent-root");

    /** Localizador da imagem/cartão do jogo Batalha Naval na página inicial. */
    private final By battleshipGameCard = By.cssSelector(".game-item:nth-child(1) .img-fluid");

    /** Localizador do botão para abrir o menu lateral de navegação. */
    private final By sideMenuButton = By.xpath("//span/button/span[3]");

    /** Localizador da opção "Meus torneios" no menu lateral. */
    private final By myTournamentsLink = By.xpath("//*[self::a or self::button][contains(.,'Meus torneios')]");
    /**
     * Construtor da classe Page Object para a User Story 14.
     *
     * @param driver instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory14(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página inicial da plataforma PaperGames, define a dimensão da janela
     * e fecha o banner de cookies caso este seja apresentado.
     */
    public void openHomePage() {
        driver.get(PAGE_URL);
        driver.manage().window().setSize(new Dimension(576, 674));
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
     * Seleciona o jogo Batalha Naval na página inicial.
     */
    public void selectBattleshipGame() {
        safeClick(battleshipGameCard);
    }

    /**
     * Abre o menu lateral de navegação.
     */
    public void openSideMenu() {
        safeClick(sideMenuButton);
    }

    /**
     * Clica na opção para aceder à página da lista de torneios.
     */
    public void openTournamentsPage() {
        safeClick(myTournamentsLink);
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
     * Verifica se o acesso à secção de torneios foi efetuado (apresentando a lista de torneios
     * ou a mensagem de autenticação necessária para "Meus torneios").
     *
     * @return {@code true} se a página de torneios ou o aviso de autenticação estiver visível.
     */
    public boolean isTournamentsPageDisplayed() {
        try {
            return wait.until(d -> {
                String url = d.getCurrentUrl().toLowerCase();
                if (url.contains("tournament") || url.contains("torneio")) {
                    return true;
                }
                return !d.findElements(By.xpath(
                        "//*[self::h1 or self::h2 or self::h3 or self::p][contains(., 'Você não está autenticado')]"
                )).isEmpty();
            });
        } catch (TimeoutException e) {
            return false;
        }
    }
}
