package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe base dos Page Objects do papergames.io.
 * <p>
 * Reúne o que é comum a todas as páginas testadas: abrir a página,
 * recusar o aviso de cookies, clicar com espera e fazer pausas.
 * Os Page Objects de cada User Story estendem esta classe.
 *
 * @author Beatriz Afonso (122668)
 */
public abstract class PaperGamesPage {

    /** Endereço da página da Batalha Naval. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Botão "Do not consent" do aviso de cookies. */
    private static final By DO_NOT_CONSENT_BUTTON = By.cssSelector("button.fc-cta-do-not-consent");

    /** Contentor do aviso de cookies. */
    private static final By CONSENT_ROOT = By.cssSelector(".fc-consent-root");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * @param driver o WebDriver usado no teste
     */
    protected PaperGamesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página indicada e recusa o aviso de cookies.
     *
     * @param url endereço a abrir
     */
    protected void openAndRejectCookies(String url) {
        driver.get(url);
        rejectCookies();
    }

    /**
     * Recusa os cookies ("Do not consent"). O aviso aparece sempre, porque o
     * browser do Selenium começa sem cookies guardados, mas só passado algum
     * tempo; se não aparecer em 10 segundos, o teste continua.
     */
    public void rejectCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(DO_NOT_CONSENT_BUTTON)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(CONSENT_ROOT));
        } catch (TimeoutException e) {
            // o aviso de cookies não apareceu: não há nada para fechar
        }
    }

    /**
     * Espera que o elemento possa ser clicado, clica, e faz uma pequena
     * pausa para a execução ser parecida com a de uma pessoa.
     *
     * @param element o elemento a clicar
     */
    protected void clickWhenReady(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        pause(1000);
    }

    /**
     * Pausa a execução durante o tempo indicado.
     *
     * @param millis tempo de pausa em milissegundos
     */
    protected void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}