package iscteiul.ista.blackbattleship.navigationandsetup.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object correspondente à User Story 2 (History),
 * utilizando Selenide e o padrão Page Factory.
 */
// page_url = https://papergames.io/en/battleship
public class HistoryPage {

    private static final String URL_HISTORY = "https://papergames.io/en/battleship/history";

    @FindBy(xpath = "//span/button/span[3]")
    private SelenideElement menuLateralBtn;

    @FindBy(css = ".py-0:nth-child(1) > .user-profile")
    private SelenideElement primeiraPartidaHistorico;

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
     * Acede à página do histórico de partidas.
     */
    public void acederAoHistorico() {
        open(URL_HISTORY);
    }

    /**
     * Valida que o URL atual contém o texto esperado.
     */
    public void validarUrlContem(String parteUrl) {
        webdriver().shouldHave(urlContaining(parteUrl));
    }

    /**
     * Seleciona a primeira partida apresentada na tabela do histórico, caso exista.
     */
    public void selecionarPartidaNoHistorico() {
        if (primeiraPartidaHistorico.exists() && primeiraPartidaHistorico.isDisplayed()) {
            primeiraPartidaHistorico.click();
        }
    }
}