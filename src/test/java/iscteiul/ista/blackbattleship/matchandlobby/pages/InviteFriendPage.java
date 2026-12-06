package iscteiul.ista.blackbattleship.matchandlobby.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Página-objeto da sala criada com "Play with a friend" (US9).
 * <p>
 * O link de convite está num {@code span} dentro de {@code app-copy-text};
 * ao clicar nele o link é copiado e o {@code span} ganha a animação
 * {@code bounceIn}.
 * <p>
 * page_url = https://papergames.io/en/r/&lt;código&gt; (diferente em cada sala)
 *
 * @author Beatriz Afonso (122668)
 */
public class InviteFriendPage extends BasePage {

    /** Texto com o link de convite. */
    @FindBy(css = "app-invite-friend app-copy-text .copy-text > span")
    private SelenideElement inviteLink;

    /** @return o link de convite */
    public SelenideElement inviteLink() {
        return inviteLink;
    }

    /**
     * Devolve o código da sala, que está no endereço do browser
     * (ex.: "Sv2gjHzyh" em https://papergames.io/en/r/Sv2gjHzyh).
     *
     * @return o código da sala
     */
    public String roomCode() {
        webdriver().shouldHave(urlContaining("/r/"));
        return url().split("/r/")[1].split("[/?#]")[0];
    }

    /**
     * Clica no link de convite para o copiar.
     *
     * @return esta página
     */
    public InviteFriendPage copyInviteLink() {
        inviteLink.click();
        return this;
    }
}
