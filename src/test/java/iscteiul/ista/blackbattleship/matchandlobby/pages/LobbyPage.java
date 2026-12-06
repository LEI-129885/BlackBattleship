package iscteiul.ista.blackbattleship.matchandlobby.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selenide.page;

/**
 * Página-objeto da página inicial da Batalha Naval (o "lobby"), com os botões
 * para começar a jogar e o ranking de jogadores (US6, US7, US8, US9 e US10).
 * <p>
 * page_url = https://papergames.io/en/battleship
 *
 * @author Beatriz Afonso (122668)
 */
public class LobbyPage extends BasePage {

    /** Botão "Play vs robot" (o texto, para não carregar no ⚙). */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play vs robot')]//span[contains(@class,'flex-grow-1')]")
    private SelenideElement playVsRobotButton;

    /** Botão de definições (⚙) dentro do botão "Play vs robot". */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play vs robot')]/button/span[2]/button")
    private SelenideElement robotSettingsButton;

    /** Botão "Play with a friend" (o texto, para não carregar no ⚙). */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play with a friend')]//span[contains(@class,'flex-grow-1')]")
    private SelenideElement playWithFriendButton;

    /** Linhas do ranking de jogadores (uma por jogador). */
    @FindBy(css = "tr.item[app-tournament-leaderboard-player]")
    private ElementsCollection rankingRows;

    /** Pontuações do ranking (última coluna de cada linha). */
    @FindBy(css = "tr.item[app-tournament-leaderboard-player] td.text-end")
    private ElementsCollection rankingScoreCells;

    /**
     * Abre as definições (⚙) da partida contra o robot.
     *
     * @return a janela de definições da partida
     */
    public GameSettingsDialog openRobotSettings() {
        robotSettingsButton.click();
        return page(GameSettingsDialog.class);
    }

    /**
     * Inicia uma partida contra o robot.
     *
     * @param nickname o nickname a usar
     * @return o ecrã da partida
     */
    public GamePage playVsRobot(String nickname) {
        playVsRobotButton.click();
        enterNicknameIfAsked(nickname);
        return page(GamePage.class);
    }

    /**
     * Escolhe jogar com um amigo, o que cria uma sala com um link de convite.
     *
     * @param nickname o nickname a usar
     * @return a página da sala de convite
     */
    public InviteFriendPage playWithFriend(String nickname) {
        playWithFriendButton.click();
        enterNicknameIfAsked(nickname);
        return page(InviteFriendPage.class);
    }

    /**
     * Devolve as linhas do ranking, depois de esperar que tenha jogadores.
     *
     * @return as linhas do ranking
     */
    public ElementsCollection ranking() {
        return rankingRows.shouldHave(sizeGreaterThan(0));
    }

    /**
     * Devolve a linha de um jogador do ranking.
     *
     * @param index índice do jogador (0 = primeiro)
     * @return a linha do jogador
     */
    public SelenideElement rankingRow(int index) {
        return ranking().get(index);
    }

    /**
     * Devolve as pontuações do ranking, pela ordem em que aparecem.
     *
     * @return a lista de pontuações
     */
    public List<Integer> rankingScores() {
        return rankingScoreCells.shouldHave(sizeGreaterThan(0)).texts().stream()
                .map(score -> Integer.parseInt(score.trim()))
                .toList();
    }
}
