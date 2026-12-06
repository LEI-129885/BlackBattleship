package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da Batalha Naval (papergames.io) para a
 * User Story 9 — Convidar um amigo para jogar.
 * <p>
 * Ao escolher "Play with a friend", o site cria uma sala ({@code /en/r/<código>})
 * e mostra o link de convite dentro de {@code app-invite-friend}. O link está
 * num {@code span} dentro de {@code app-copy-text}; ao clicar nele o link é
 * copiado e o {@code span} ganha a animação {@code bounceIn}.
 * <p>
 * page_url = https://papergames.io/en/battleship
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory9 extends PaperGamesPage {

    /** Botão "Play with a friend" (o texto do botão, para não carregar no ⚙). */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play with a friend')]//span[contains(@class,'flex-grow-1')]")
    private WebElement playWithFriendButton;

    /** Texto com o link de convite. */
    @FindBy(css = "app-invite-friend app-copy-text .copy-text > span")
    private WebElement inviteLink;

    /** Caixa de texto do nickname (só aparece se o jogador ainda não tiver nickname). */
    private static final By NICKNAME_INPUT = By.cssSelector("app-guest-registration-dialog input");

    /** O link de convite depois de copiado (com a animação bounceIn). */
    private static final By COPIED_LINK = By.cssSelector("app-invite-friend app-copy-text span.bounceIn");

    /**
     * Cria o Page Object e inicializa os elementos com o PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory9(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /** Abre a página da Batalha Naval e recusa o aviso de cookies. */
    public void open() {
        openAndRejectCookies(BATTLESHIP_URL);
    }

    /**
     * Escolhe jogar com um amigo e, se for pedido, escreve o nickname.
     *
     * @param nickname o nickname a usar
     */
    public void playWithFriend(String nickname) {
        clickWhenReady(playWithFriendButton);
        enterNicknameIfAsked(nickname);
    }

    /**
     * Devolve o link de convite mostrado na sala.
     *
     * @return o link de convite
     */
    public String getInviteLink() {
        return wait.until(ExpectedConditions.visibilityOf(inviteLink)).getText().trim();
    }

    /**
     * Devolve o código da sala criada, que está no endereço do browser
     * (ex.: "Sv2gjHzyh" em https://papergames.io/en/r/Sv2gjHzyh).
     *
     * @return o código da sala
     */
    public String getRoomCode() {
        wait.until(ExpectedConditions.urlContains("/r/"));
        String path = driver.getCurrentUrl().split("/r/")[1];
        return path.split("[/?#]")[0];
    }

    /** Clica no link de convite para o copiar. */
    public void copyInviteLink() {
        clickWhenReady(inviteLink);
    }

    /**
     * Indica se o site mostrou que o link foi copiado (animação bounceIn).
     *
     * @return true se o link tiver a animação de copiado
     */
    public boolean isLinkCopied() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(COPIED_LINK)).isDisplayed();
    }

    /**
     * Escreve o nickname se a janela de registo aparecer em poucos segundos.
     * No browser limpo do Selenium aparece sempre; num browser que já tenha
     * nickname guardado não aparece, e o teste continua.
     *
     * @param nickname o nickname a usar
     */
    private void enterNicknameIfAsked(String nickname) {
        try {
            WebElement input = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
            input.sendKeys(nickname);
            pause(1000);
            input.sendKeys(Keys.ENTER);
        } catch (TimeoutException e) {
            // a janela do nickname não apareceu: o jogador já tem nickname
        }
    }
}
