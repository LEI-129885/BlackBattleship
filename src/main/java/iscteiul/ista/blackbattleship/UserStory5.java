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
 * Classe Page Object correspondente à User Story 5:
 * Iniciar uma partida contra o robot (Play vs Robot), introduzindo e confirmando o nickname do jogador.
 *
 * <p>Encapsula os localizadores CSS/XPath e as interações com os elementos da página.</p>
 */
public class UserStory5 {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By playVsRobotBtn = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInput = By.cssSelector(".input-xl");
    private final By continueBtn = By.xpath("//button[@type='submit' and contains(.,'Continue')]");
    private final By iniciarPartidaBtn = By.cssSelector(".hover");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} utilizada para controlar o browser.
     */
    public UserStory5(WebDriver driver) {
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
     * Clica na opção "Play vs Robot" na página inicial da Batalha Naval.
     */
    public void clicarPlayVsRobot() {
        aceitarConsentimentoSeExistir();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotBtn));
        btn.click();
        pausar(1000);
    }

    /**
     * Introduz o nickname do jogador no diálogo de registo de convidado,
     * disparando o evento {@code input} para ativar o botão de confirmação.
     *
     * @param nickname nome de jogador a introduzir.
     */
    public void introduzirNickname(String nickname) {
        aceitarConsentimentoSeExistir();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "var el = document.querySelector('.input-xl');" +
                        "el.value = arguments[0];" +
                        "el.dispatchEvent(new Event('input', { bubbles: true }));",
                nickname
        );
        pausar(1000);
    }

    /**
     * Confirma o nickname clicando no botão "Continue".
     */
    public void confirmarNickname() {
        WebElement btnContinue = wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        btnContinue.click();
        pausar(1000);
    }

    /**
     * Inicia a partida contra o robot clicando no elemento interativo da preparação do jogo,
     * caso esteja disponível.
     */
    public void iniciarPartidaContraRobot() {
        aceitarConsentimentoSeExistir();
        var elementos = driver.findElements(iniciarPartidaBtn);
        if (!elementos.isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(elementos.get(0))).click();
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
