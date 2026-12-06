package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object do ecrã de jogo da Batalha Naval (papergames.io) para a
 * User Story 7 — Atacar uma posição do tabuleiro adversário.
 * <p>
 * O tabuleiro do adversário é uma tabela {@code table.table-board} com um id
 * que começa por {@code board_ai}. Cada célula é um {@code td} com a classe
 * {@code cell-<linha>-<coluna>} (de 0 a 9), por exemplo {@code cell-0-0}.
 * Quando a célula é atacada, a classe do {@code td} não muda: o site acrescenta
 * lá dentro a marca do tiro (ponto de água ou chama), por isso o estado da
 * célula é lido a partir do seu conteúdo HTML.
 * <p>
 * page_url = https://papergames.io/en/battleship (a partida abre numa sala
 * /en/r/&lt;código&gt;, diferente em cada jogo)
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory7 extends PaperGamesPage {

    /** Botão "Play vs robot" (o texto do botão, para não carregar no ⚙). */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play vs robot')]//span[contains(@class,'flex-grow-1')]")
    private WebElement playVsRobotButton;

    /** Caixa de texto do nickname, na janela de registo de convidado. */
    @FindBy(css = "app-guest-registration-dialog input")
    private WebElement nicknameInput;

    /** Cabeçalho "Attack your opponent!", que tem a classe "attack" quando é a vez do jogador. */
    @FindBy(css = ".header.attack")
    private WebElement attackHeader;

    /**
     * Cria o Page Object e inicializa os elementos com o PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory7(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /** Abre a página da Batalha Naval e recusa o aviso de cookies. */
    public void open() {
        openAndRejectCookies(BATTLESHIP_URL);
    }

    /**
     * Inicia uma partida contra o robot com as definições por defeito.
     *
     * @param nickname o nickname a usar
     */
    public void startGameVsRobot(String nickname) {
        clickWhenReady(playVsRobotButton);
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.sendKeys(nickname);
        pause(1000);
        nicknameInput.sendKeys(Keys.ENTER);
    }

    /**
     * Espera que seja a vez do jogador ("Attack your opponent!").
     *
     * @return true quando o cabeçalho de ataque está visível
     */
    public boolean isPlayerTurn() {
        return wait.until(ExpectedConditions.visibilityOf(attackHeader)).isDisplayed();
    }

    /**
     * Devolve o conteúdo HTML atual de uma célula do tabuleiro do adversário,
     * que muda quando a célula é atacada.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return o conteúdo HTML da célula
     */
    public String getCellState(int row, int column) {
        return getOpponentCell(row, column).getAttribute("innerHTML");
    }

    /**
     * Dispara sobre uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void attackCell(int row, int column) {
        clickWhenReady(getOpponentCell(row, column));
    }

    /**
     * Espera até o conteúdo da célula ser diferente do indicado, ou seja, até a
     * célula ficar marcada como água ou como acerto.
     *
     * @param row           linha (0 a 9)
     * @param column        coluna (0 a 9)
     * @param previousState o conteúdo HTML que a célula tinha antes do tiro
     * @return true se a célula mudou de estado
     */
    public boolean waitForCellToChange(int row, int column, String previousState) {
        return wait.until(d -> !getCellState(row, column).equals(previousState));
    }

    /**
     * Encontra uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return o elemento td da célula
     */
    private WebElement getOpponentCell(int row, int column) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(opponentCellLocator(row, column)));
    }

    /**
     * Localizador de uma célula do tabuleiro do adversário (tabela board_ai).
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return o localizador CSS da célula
     */
    private By opponentCellLocator(int row, int column) {
        return By.cssSelector("table[id^='board_ai'] td.cell-" + row + "-" + column);
    }
}