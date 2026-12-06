package iscteiul.ista.blackbattleship.navigationandsetup.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object correspondente à User Story 1 (Game Guides),
 * utilizando Selenide e o padrão Page Factory.
 */
// page_url = https://papergames.io/en/battleship
public class GameGuidesPage {

    @FindBy(xpath = "//span/button/span[3]")
    private SelenideElement menuLateralBtn;

    @FindBy(xpath = "//span[contains(.,'Game guides')]")
    private SelenideElement gameGuidesOption;

    @FindBy(css = "h1")
    private SelenideElement tituloPagina;

    /**
     * Aceita um eventual banner/diálogo de consentimento, incluindo dentro de iframes.
     */
    public void aceitarConsentimentoSeExistir() {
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
     * Abre o menu lateral da página da Batalha Naval.
     */
    public void abrirMenuLateral() {
        aceitarConsentimentoSeExistir();
        menuLateralBtn.shouldBe(visible).click();
    }

    /**
     * Clica na opção "Game guides" e muda o foco para a nova aba aberta.
     */
    public void clicarGameGuidesEMudarDeAba() {
        aceitarConsentimentoSeExistir();
        gameGuidesOption.shouldBe(visible).click();
        switchTo().window(1);
    }

    /**
     * Valida que o título principal (h1) corresponde ao texto esperado.
     */
    public void validarTituloPagina(String tituloEsperado) {
        tituloPagina.shouldBe(visible).shouldHave(exactText(tituloEsperado));
    }
}