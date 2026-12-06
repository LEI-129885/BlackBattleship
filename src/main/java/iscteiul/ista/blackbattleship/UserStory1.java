package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Classe Page Object correspondente à User Story 1:
 * Aceder aos guias de jogo ("Game guides") através do menu lateral e validar o título da página.
 *
 * <p>Encapsula os localizadores CSS/XPath e as interações com os elementos da página.</p>
 */
public class UserStory1 {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By menuLateralBtn = By.xpath("//span/button/span[3]");
    private final By gameGuidesOption = By.xpath("//span[contains(.,'Game guides')]");
    private final By tituloPagina = By.cssSelector("h1");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} utilizada para controlar o browser.
     */
    public UserStory1(WebDriver driver) {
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
        aceitarConsentimentoSeExistir();
    }

    /**
     * Fecha ou aceita um eventual diálogo/banner de consentimento caso esteja visível,
     * incluindo se estiver dentro de um {@code iframe}.
     */
    public void aceitarConsentimentoSeExistir() {
        if (tentarClicarConsentimentoNoContextoAtual()) {
            pausar(500);
            return;
        }

        var iframes = driver.findElements(By.cssSelector("iframe[id*='fc-'], iframe[src*='fundingchoices'], iframe[src*='consent']"));
        for (WebElement frame : iframes) {
            try {
                driver.switchTo().frame(frame);
                boolean clicou = tentarClicarConsentimentoNoContextoAtual();
                driver.switchTo().defaultContent();
                if (clicou) {
                    pausar(500);
                    return;
                }
            } catch (Exception ignored) {
                driver.switchTo().defaultContent();
            }
        }
    }

    /**
     * Procura e clica num botão de consentimento no contexto DOM atual.
     *
     * @return {@code true} se conseguiu clicar num botão de consentimento; {@code false} caso contrário.
     */
    private boolean tentarClicarConsentimentoNoContextoAtual() {
        By[] possiveisBotoes = {
                By.cssSelector(".fc-cta-consent, .fc-choice-button, button.fc-cta-consent"),
                By.xpath("//button[contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree') or contains(.,'Allow') or contains(.,'Aceitar') or contains(.,'Consentir')]")
        };

        for (By seletor : possiveisBotoes) {
            for (WebElement el : driver.findElements(seletor)) {
                try {
                    if (el.isDisplayed() && el.isEnabled()) {
                        el.click();
                        return true;
                    }
                } catch (Exception ignored) {
                    // Continua para o próximo elemento
                }
            }
        }
        return false;
    }

    /**
     * Clica no botão do menu lateral para expandir as opções de navegação.
     */
    public void abrirMenuLateral() {
        aceitarConsentimentoSeExistir();
        WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(menuLateralBtn));
        menuBtn.click();
        pausar(1000);
    }

    /**
     * Clica na opção "Game guides" e muda o foco do browser para a nova aba aberta.
     */
    public void clicarGameGuidesEMudarDeAba() {
        aceitarConsentimentoSeExistir();
        String janelaOriginal = driver.getWindowHandle();

        WebElement gameGuidesBtn = wait.until(ExpectedConditions.elementToBeClickable(gameGuidesOption));
        gameGuidesBtn.click();
        pausar(1000);

        wait.until(d -> d.getWindowHandles().size() > 1);
        Set<String> janelas = driver.getWindowHandles();
        for (String janela : janelas) {
            if (!janela.equals(janelaOriginal)) {
                driver.switchTo().window(janela);
                break;
            }
        }
        pausar(1000);
    }

    /**
     * Obtém o texto do título principal ({@code h1}) da página dos guias de jogo.
     *
     * @return texto do elemento {@code h1}.
     */
    public String obterTituloPagina() {
        WebElement h1 = wait.until(ExpectedConditions.visibilityOfElementLocated(tituloPagina));
        return h1.getText();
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