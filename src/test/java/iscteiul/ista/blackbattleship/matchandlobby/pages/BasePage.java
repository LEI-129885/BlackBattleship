package iscteiul.ista.blackbattleship.matchandlobby.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * Classe base das páginas-objeto da test suite "Partida e Lobby".
 * <p>
 * Reúne o comportamento comum a todas as páginas do papergames.io:
 * recusar o aviso de cookies e escrever o nickname quando o site o pede.
 *
 * @author Beatriz Afonso (122668)
 */
public abstract class BasePage {

    /** Endereço da página da Batalha Naval. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /**
     * Recusa os cookies ("Do not consent"). O aviso aparece porque o browser
     * do Selenide começa sem cookies guardados; se não aparecer, o teste continua.
     */
    public void rejectCookies() {
        SelenideElement doNotConsent = $("button.fc-cta-do-not-consent");
        try {
            doNotConsent.shouldBe(visible, Duration.ofSeconds(10)).click();
            $(".fc-consent-root").should(disappear);
        } catch (UIAssertionError e) {
            // o aviso de cookies não apareceu: não há nada para fechar
        }
    }

    /**
     * Escreve o nickname se a janela de registo de convidado aparecer.
     *
     * @param nickname o nickname a usar
     */
    protected void enterNicknameIfAsked(String nickname) {
        SelenideElement input = $("app-guest-registration-dialog input");
        try {
            input.shouldBe(visible, Duration.ofSeconds(5)).setValue(nickname).pressEnter();
            input.should(disappear);
        } catch (UIAssertionError e) {
            // a janela do nickname não apareceu: o jogador já tem nickname
        }
    }
}
