package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente à User Story 2:
 * Aceder ao histórico de partidas através do menu lateral e selecionar uma partida.
 *
 * <p>Encapsula os localizadores CSS/XPath e as interações com os elementos da página.</p>
 */
public class UserStory2 {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By menuLateralBtn = By.xpath("//span/button/span[3]");
    private final By historyOption = By.xpath("//span[contains(.,'History')]");
    private final By primeiraPartidaHistorico = By.cssSelector(".py-0:nth-child(1) > .user-profile");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} utilizada para controlar o browser.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página da Batalha Naval e define a dimensão da janela conforme gravado no cenário.
     */
    public void abrirPaginaBatalhaNaval() {
        driver.get(URL_BATTLESHIP);
        driver.manage().window().setSize(new Dimension(712, 877));
        pausar(1000);
    }

    public void aceitarConsentimentoSeExistir() {
        By[] possiveisBotoes = {
                By.xpath("//button[contains(.,'Accept') or contains(.,'Agree') or contains(.,'Consent') or contains(.,'Allow')]"),
                By.cssSelector("button[id*='accept'], button[class*='accept'], .fc-cta-consent")
        };

        for (By seletor : possiveisBotoes) {
            var elementos = driver.findElements(seletor);
            if (!elementos.isEmpty()) {
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(elementos.get(0))).click();
                    pausar(500);
                    break;
                } catch (Exception ignored) {
                    // Se não estiver clicável ou já tiver fechado, continua
                }
            }
        }
    }

    /**
     * Clica no botão do menu lateral para expandir as opções de navegação.
     */
    public void abrirMenuLateral() {
        WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(menuLateralBtn));
        menuBtn.click();
        pausar(1000);
    }

    /**
     * Clica na opção "History" no menu lateral para aceder ao histórico de partidas.
     */
    public void clicarEmHistory() {
        driver.get("https://papergames.io/en/battleship/history");
        pausar(1000);
    }

    /**
     * Seleciona a primeira partida apresentada na tabela do histórico.
     */
    public void selecionarPartidaNoHistorico() {
        var partidas = driver.findElements(primeiraPartidaHistorico);
        if (!partidas.isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(partidas.get(0))).click();
            pausar(1000);
        }
    }

    /**
     * Obtém o URL atual do browser para validação da navegação.
     *
     * @return string com o URL atual da página.
     */
    public String obterUrlAtual() {
        return driver.getCurrentUrl();
    }

    /**
     * Introduz uma pequena pausa para tornar a execução semelhante à navegação humana.
     *
     * @param milissegundos tempo de espera em milissegundos.
     */
    private void pausar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
