package iscteiul.ista.blackbattleship.navigationandsetup.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object correspondente à User Story 4 (Create Tournament),
 * utilizando Selenide e o padrão Page Factory.
 */
// page_url = https://papergames.io/en/battleship
public class CreateTournamentPage {

    @FindBy(css = ".position-relative > .front")
    private SelenideElement createTournamentBtn;

    @FindBy(id = "tf-name")
    private SelenideElement tournamentNameInput;

    @FindBy(css = ".mat-mdc-tooltip-trigger:nth-child(2) > .choice__label")
    private SelenideElement bracketModeOption;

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
     * Clica na opção "Create tournament" para abrir o formulário de criação de torneio.
     */
    public void clicarCriarTorneio() {
        aceitarConsentimentoSeExistir();
        createTournamentBtn.shouldBe(visible).click();
    }

    /**
     * Preenche o campo do nome do torneio com o valor indicado.
     *
     * @param nomeTorneio nome a atribuir ao torneio.
     */
    public void preencherNomeTorneio(String nomeTorneio) {
        aceitarConsentimentoSeExistir();
        tournamentNameInput.shouldBe(visible).setValue(nomeTorneio);
    }

    /**
     * Altera o modo do torneio selecionando a segunda opção (Bracket).
     */
    public void alterarModoTorneioParaBracket() {
        aceitarConsentimentoSeExistir();
        bracketModeOption.shouldBe(visible).click();
    }

    /**
     * Valida que o campo do nome do torneio tem o valor esperado.
     *
     * @param nomeEsperado nome esperado no campo {@code tf-name}.
     */
    public void validarNomeTorneio(String nomeEsperado) {
        tournamentNameInput.shouldBe(visible).shouldHave(value(nomeEsperado));
    }
}