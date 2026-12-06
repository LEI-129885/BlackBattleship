package iscteiul.ista.blackbattleship.navigationandsetup.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object correspondente à User Story 3 (Shop),
 * utilizando Selenide e o padrão Page Factory.
 */
// page_url = https://papergames.io/en/battleship
public class ShopPage {

    @FindBy(xpath = "//span/button/span[3]")
    private SelenideElement menuLateralBtn;

    @FindBy(xpath = "//a[contains(@href,'/en/shop')]")
    private SelenideElement shopOption;

    @FindBy(xpath = "//img[@alt='Emojis']/ancestor::a[1] | //img[@alt='Emojis']")
    private SelenideElement emojisSection;

    @FindBy(xpath = "//img[@alt='Monsters']/ancestor::a[1] | //img[@alt='Monsters']")
    private SelenideElement monstersSection;

    @FindBy(css = ".xng-breadcrumb-link")
    private SelenideElement shopBreadcrumbLink;

    /**
     * Aceita um eventual banner/diálogo de consentimento, incluindo dentro de iframes.
     */
    public void aceitarConsentimentoSeExistir() {
        SelenideElement botaoConsent = $(".fc-cta-consent");
        try {
            botaoConsent.shouldBe(visible, java.time.Duration.ofSeconds(3)).click();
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
     * Abre o menu lateral da página da Batalha Naval.
     */
    public void abrirMenuLateral() {
        aceitarConsentimentoSeExistir();
        menuLateralBtn.shouldBe(visible).click();
    }

    /**
     * Clica na opção "Shop" para abrir a loja.
     */
    public void abrirLoja() {
        aceitarConsentimentoSeExistir();
        shopOption.shouldBe(visible).click();
    }

    /**
     * Acede à secção de Emojis na loja.
     */
    public void acederSeccaoEmojis() {
        aceitarConsentimentoSeExistir();
        emojisSection.shouldBe(visible).click();
    }

    /**
     * Acede à secção de Monsters (Avatares) na loja.
     */
    public void acederSeccaoMonsters() {
        monstersSection.shouldBe(visible).click();
    }

    /**
     * Regressa à página principal da loja através da ligação "Shop" na navegação (breadcrumb).
     */
    public void voltarParaLoja() {
        shopBreadcrumbLink.shouldBe(visible).click();
    }

    /**
     * Valida que o URL atual contém o texto esperado.
     */
    public void validarUrlContem(String parteUrl) {
        webdriver().shouldHave(urlContaining(parteUrl));
    }
}