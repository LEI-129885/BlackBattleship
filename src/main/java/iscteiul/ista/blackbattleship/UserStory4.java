package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente à User Story 4:
 * Aceder à criação de torneio, introduzir o nome do torneio e alterar o modo do torneio.
 *
 * <p>Encapsula os localizadores CSS/XPath/ID e as interações com os elementos da página.</p>
 */
public class UserStory4 {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By createTournamentBtn = By.cssSelector(".position-relative > .front");
    private final By tournamentNameInput = By.id("tf-name");
    private final By bracketModeOption = By.cssSelector(".mat-mdc-tooltip-trigger:nth-child(2) > .choice__label");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} utilizada para controlar o browser.
     */
    public UserStory4(WebDriver driver) {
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
     * Clica na opção "Create tournament" para abrir o formulário de criação de torneio.
     */
    public void clicarCriarTorneio() {
        aceitarConsentimentoSeExistir();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(createTournamentBtn));
        btn.click();
        pausar(1000);
    }

    /**
     * Preenche o campo do nome do torneio com o valor indicado,
     * disparando o evento {@code input} para atualizar o estado do formulário.
     *
     * @param nomeTorneio nome a atribuir ao torneio.
     */
    public void preencherNomeTorneio(String nomeTorneio) {
        aceitarConsentimentoSeExistir();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tournamentNameInput));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "var el = document.getElementById('tf-name');" +
                        "el.value = arguments[0];" +
                        "el.dispatchEvent(new Event('input', { bubbles: true }));",
                nomeTorneio
        );
        pausar(1000);
    }

    /**
     * Altera o modo do torneio selecionando a segunda opção (Bracket).
     */
    public void alterarModoTorneioParaBracket() {
        aceitarConsentimentoSeExistir();
        WebElement modoBracket = wait.until(ExpectedConditions.elementToBeClickable(bracketModeOption));
        modoBracket.click();
        pausar(1000);
    }

    /**
     * Obtém o valor atual preenchido no campo do nome do torneio.
     *
     * @return valor atual do atributo {@code value} do campo {@code tf-name}.
     */
    public String obterNomeTorneio() {
        WebElement campoNome = wait.until(ExpectedConditions.visibilityOfElementLocated(tournamentNameInput));
        return campoNome.getAttribute("value");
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