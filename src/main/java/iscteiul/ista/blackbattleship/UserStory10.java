package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object da página da Batalha Naval (papergames.io) para a
 * User Story 10 — Consultar o ranking de jogadores.
 * <p>
 * Cada jogador do ranking é uma linha {@code tr.item} (componente
 * {@code app-tournament-leaderboard-player}) com: a posição (1.ª coluna,
 * ex.: "1."), o nome ({@code span.player-name}), a bandeira do país
 * ({@code span.flag}, com o código do país no atributo title) e a pontuação
 * ({@code td.text-end}).
 * <p>
 * page_url = https://papergames.io/en/battleship
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory10 extends PaperGamesPage {

    /** Linhas do ranking (uma por jogador). */
    @FindBy(css = "tr.item[app-tournament-leaderboard-player]")
    private List<WebElement> rankingRows;

    private static final By ROW = By.cssSelector("tr.item[app-tournament-leaderboard-player]");
    private static final By POSITION = By.cssSelector("td:first-child");
    private static final By NAME = By.cssSelector("span.player-name");
    private static final By FLAG = By.cssSelector("span.flag");
    private static final By SCORE = By.cssSelector("td.text-end");

    /**
     * Cria o Page Object e inicializa os elementos com o PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory10(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /** Abre a página da Batalha Naval, recusa os cookies e espera pelo ranking. */
    public void open() {
        openAndRejectCookies(BATTLESHIP_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ROW));
    }

    /**
     * Devolve o número de jogadores mostrados no ranking.
     *
     * @return o número de linhas do ranking
     */
    public int getPlayerCount() {
        return rankingRows.size();
    }

    /**
     * Devolve a posição de um jogador, tal como aparece (ex.: "1.").
     *
     * @param index índice do jogador na lista (0 = primeiro)
     * @return o texto da posição
     */
    public String getPosition(int index) {
        return rankingRows.get(index).findElement(POSITION).getText().trim();
    }

    /**
     * Devolve o nome de um jogador.
     *
     * @param index índice do jogador na lista (0 = primeiro)
     * @return o nome do jogador
     */
    public String getName(int index) {
        return rankingRows.get(index).findElement(NAME).getAttribute("title").trim();
    }

    /**
     * Indica se o jogador tem a bandeira do país.
     *
     * @param index índice do jogador na lista (0 = primeiro)
     * @return true se a bandeira estiver presente
     */
    public boolean hasFlag(int index) {
        return !rankingRows.get(index).findElements(FLAG).isEmpty();
    }

    /**
     * Devolve a pontuação de um jogador.
     *
     * @param index índice do jogador na lista (0 = primeiro)
     * @return a pontuação do jogador
     */
    public int getScore(int index) {
        return Integer.parseInt(rankingRows.get(index).findElement(SCORE).getText().trim());
    }

    /**
     * Devolve as pontuações de todos os jogadores, pela ordem do ranking.
     *
     * @return a lista de pontuações
     */
    public List<Integer> getScores() {
        List<Integer> scores = new ArrayList<>();
        for (int i = 0; i < getPlayerCount(); i++) {
            scores.add(getScore(i));
        }
        return scores;
    }
}
