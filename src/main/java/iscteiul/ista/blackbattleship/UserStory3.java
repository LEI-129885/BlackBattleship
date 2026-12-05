package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente à User Story 3:
 * Aceder à loja (Shop) a partir do menu lateral e navegar entre as secções de itens (Emojis e Avatares/Monsters).
 *
 * <p>Encapsula os localizadores CSS/XPath e as interações com os elementos da página.</p>
 */
public class UserStory3 {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By menuLateralBtn = By.xpath("//span/button/span[3]");
    private final By shopOption = By.xpath("//a[contains(@href,'/en/shop')]");
    private final By emojisSection = By.xpath("//img[@alt='Emojis']/ancestor::a[1] | //img[@alt='Emojis']");
    private final By monstersSection = By.xpath("//img[@alt='Monsters']/ancestor::a[1] | //img[@alt='Monsters']");
    private final By shopBreadcrumbLink = By.cssSelector(".xng-breadcrumb-link");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} utilizada para controlar o browser.
     */
    public UserStory3(WebDriver driver) {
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

    /**
     * Fecha ou aceita um eventual diálogo/banner de consentimento caso esteja visível.
     */
    public void aceitarConsentimentoSeExistir() {
        By[] possiveisBotoes = {
                By.cssSelector(".fc-cta-consent, .fc-choice-button, button.fc-cta-consent"),
                By.xpath("//button[contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree') or contains(.,'Allow') or contains(.,'Aceitar') or contains(.,'Consentir')]")
        };

        for (By seletor : possiveisBotoes) {
            var elementos = driver.findElements(seletor);
            for (WebElement el : elementos) {
                try {
                    if (el.isDisplayed() && el.isEnabled()) {
                        wait.until(ExpectedConditions.elementToBeClickable(el)).click();
                        pausar(500);
                        return;
                    }
                } catch (Exception ignored) {
                    // Continua para o próximo candidato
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
     * Clica na opção "Shop" para abrir a loja.
     */
    public void abrirLoja() {
        aceitarConsentimentoSeExistir();
        WebElement shopLink = wait.until(ExpectedConditions.elementToBeClickable(shopOption));
        shopLink.click();
        pausar(1000);
    }

    /**
     * Acede à secção de Emojis na loja.
     */
    public void acederSeccaoEmojis() {
        WebElement emojisBtn = wait.until(ExpectedConditions.elementToBeClickable(emojisSection));
        emojisBtn.click();
        pausar(1000);
    }

    /**
     * Acede à secção de Monsters (Avatares) na loja.
     */
    public void acederSeccaoMonsters() {
        WebElement monstersBtn = wait.until(ExpectedConditions.elementToBeClickable(monstersSection));
        monstersBtn.click();
        pausar(1000);
    }

    /**
     * Regressa à página principal da loja através da ligação "Shop" na navegação (breadcrumb).
     */
    public void voltarParaLoja() {
        WebElement voltarShop = wait.until(ExpectedConditions.elementToBeClickable(shopBreadcrumbLink));
        voltarShop.click();
        pausar(1000);
    }

    /**
     * Obtém o URL atual do browser.
     *
     * @return URL atual.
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
