package iscteiul.ista.blackbattleship.navigationandsetup.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object correspondente à User Story 5 (Play vs Robot),
 * utilizando Selenide e o padrão Page Factory.
 */
// page_url = https://papergames.io/en/battleship
public class PlayVsRobotPage {

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotBtn;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[@type='submit' and contains(.,'Continue')]")
    private SelenideElement continueBtn;

    @FindBy(css = ".hover")
    private SelenideElement iniciarPartidaBtn;

    /**
     * Aceita um eventual banner/diálogo de consentimento, incluindo dentro de iframes.
     */
    public void aceitarConsentimentoSeExistir() {
        SelenideElement botaoConsent = $(".fc-cta-consent");
        try {
            botaoConsent.shouldBe(visible, Duration.ofSeconds(3)).click();
            return;
        } catch (Throwable ignored) {
            // Se não aparecer em 3 segundos, continua normalmente
        }

        if (tentarClicarConsentimentoNoContextoAtual()) {
            return;
        }

        ElementsCollection iframes = $$("iframe[id*='fc-'], iframe[src*='fundingchoices'], iframe[src*='consent']");
        for (SelenideElement frame : iframes) {
            try {
                switchTo().frame(frame);
                boolean clicou = tentarClicarConsentimentoNoContextoAtual();
                switchTo().defaultContent();
                if (clicou) {
                    return;
                }
            } catch (Exception ignored) {
                switchTo().defaultContent();
            }
        }
    }

    private boolean tentarClicarConsentimentoNoContextoAtual() {
        ElementsCollection botoes = $$(".fc-cta-consent, .fc-choice-button, button.fc-cta-consent");
        for (SelenideElement btn : botoes) {
            if (btn.isDisplayed()) {
                btn.click();
                return true;
            }
        }

        ElementsCollection botoesTexto = $$x(
                "//button[contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree') or contains(.,'Allow') or contains(.,'Aceitar') or contains(.,'Consentir')]"
        );
        for (SelenideElement btn : botoesTexto) {
            if (btn.isDisplayed()) {
                btn.click();
                return true;
            }
        }
        return false;
    }

    /**
     * Clica na opção "Play vs Robot" na página inicial da Batalha Naval.
     */
    public void clicarPlayVsRobot() {
        aceitarConsentimentoSeExistir();
        playVsRobotBtn.shouldBe(visible).click();
    }

    /**
     * Introduz o nickname do jogador no diálogo de registo de convidado.
     *
     * @param nickname nome de jogador a introduzir.
     */
    public void introduzirNickname(String nickname) {
        aceitarConsentimentoSeExistir();
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Confirma o nickname clicando no botão "Continue".
     */
    public void confirmarNickname() {
        continueBtn.shouldBe(visible).click();
    }

    /**
     * Inicia a partida contra o robot clicando no elemento interativo da preparação do jogo,
     * caso esteja disponível.
     */
    public void iniciarPartidaContraRobot() {
        aceitarConsentimentoSeExistir();
        if (iniciarPartidaBtn.exists() && iniciarPartidaBtn.isDisplayed()) {
            iniciarPartidaBtn.click();
        }
    }

    /**
     * Valida que o URL atual contém o texto esperado.
     */
    public void validarUrlContem(String parteUrl) {
        webdriver().shouldHave(urlContaining(parteUrl));
    }
}