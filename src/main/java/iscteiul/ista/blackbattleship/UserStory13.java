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
 * Page Object Class para a User Story 13:
 * Iniciar uma partida contra o robot no jogo Batalha Naval e abortar/cancelar a partida.
 */
public class UserStory13 {

    private static final String PAGE_URL = "https://papergames.io/en/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador do botão de consentimento do banner de cookies. */
    private final By acceptCookiesButton = By.cssSelector(".fc-cta-consent");

    /** Localizador do contentor principal do banner de cookies. */
    private final By cookieOverlay = By.cssSelector(".fc-consent-root");

    /** Localizador da imagem/cartão do jogo Batalha Naval na página inicial. */
    private final By battleshipGameCard = By.cssSelector(".game-item:nth-child(1) .img-fluid");

    /** Localizador do botão para iniciar uma partida contra o robot. */
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Localizador do campo de nickname caso o diálogo de convidado apareça numa sessão limpa. */
    private final By guestNicknameInput = By.cssSelector("mat-dialog-container input");

    /** Localizador do botão de confirmação do diálogo de convidado. */
    private final By guestContinueButton = By.cssSelector("mat-dialog-container button[type='submit'], mat-dialog-container .btn-primary");

    /** Localizador do botão para abortar/sair da partida. */
    private final By abortMatchButton = By.xpath(
            "//button[contains(.,'Abort') or contains(.,'Abortar') or contains(.,'Leave') or contains(.,'Sair') or contains(.,'Cancel') or contains(.,'Cancelar')]"
    );

    /** Localizador do botão de confirmação de cancelamento da partida no diálogo. */
    private final By confirmAbortButton = By.cssSelector(".btn-danger");

    /**
     * Construtor da classe Page Object para a User Story 13.
     *
     * @param driver instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory13(WebDriver driver) {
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
     * Seleciona o jogo Batalha Naval na página inicial.
     */
    public void selectBattleshipGame() {
        safeClick(battleshipGameCard);
    }

    /**
     * Inicia uma partida contra o robot, preenchendo o nickname de convidado se for solicitado.
     */
    public void startMatchAgainstRobot() {
        safeClick(playVsRobotButton);
        handleGuestNicknameIfPresent();
    }

    /**
     * Preenche um nickname temporário se o site pedir identificação de convidado numa sessão limpa.
     */
    private void handleGuestNicknameIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement input = shortWait.until(ExpectedConditions.visibilityOfElementLocated(guestNicknameInput));
            input.clear();
            input.sendKeys("PlayerTest13");
            shortWait.until(ExpectedConditions.elementToBeClickable(guestContinueButton)).click();
        } catch (TimeoutException ignored) {
            // O diálogo de nickname não apareceu; a partida iniciou diretamente.
        }
    }

    /**
     * Clica no botão para abortar a partida em curso.
     */
    public void clickAbortMatch() {
        safeClick(abortMatchButton);
    }

    /**
     * Confirma o cancelamento da partida no diálogo de confirmação.
     */
    public void confirmAbortMatch() {
        safeClick(confirmAbortButton);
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
     * Verifica se o utilizador regressou ao ecrã principal do jogo após abortar a partida.
     *
     * @return {@code true} se o botão de iniciar partida contra o robot voltar a estar visível.
     */
    public boolean isBackToBattleshipLobby() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(playVsRobotButton)).isDisplayed();
    }
}