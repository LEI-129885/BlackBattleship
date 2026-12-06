package iscteiul.ista.blackbattleship.matchandlobby.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Selenide.$;

/**
 * Página-objeto do ecrã de uma partida contra o robot (US6, US7 e US8).
 * <p>
 * O tabuleiro do adversário é a tabela com id começado por {@code board_ai};
 * cada célula é um {@code td.cell-<linha>-<coluna>}. A barra de armas é o
 * {@code div#player_weapons}: a arma escolhida tem a classe {@code is-selected}
 * e o número de usos está num {@code span.badge}.
 *
 * @author Beatriz Afonso (122668)
 */
public class GamePage extends BasePage {

    /** Relógio do jogador (o primeiro relógio do ecrã). */
    @FindBy(xpath = "(//app-timer)[1]")
    private SelenideElement playerTimer;

    /** Nome do adversário robot. */
    @FindBy(xpath = "//span[contains(.,'Paper Man')]")
    private SelenideElement robotName;

    /** Cabeçalho "Attack your opponent!" (classe "attack" quando é a vez do jogador). */
    @FindBy(css = ".header.attack")
    private SelenideElement attackHeader;

    /** Botão da bomba na barra de armas (imagem com alt="missile"). */
    @FindBy(xpath = "//div[@id='player_weapons']/button[.//img[@alt='missile']]")
    private SelenideElement bombButton;

    /** @return o relógio do jogador */
    public SelenideElement playerTimer() {
        return playerTimer;
    }

    /** @return o nome do adversário */
    public SelenideElement robotName() {
        return robotName;
    }

    /** @return o cabeçalho que indica que é a vez do jogador */
    public SelenideElement attackHeader() {
        return attackHeader;
    }

    /** @return o botão da bomba */
    public SelenideElement bombButton() {
        return bombButton;
    }

    /** @return o contador de bombas disponíveis */
    public SelenideElement bombBadge() {
        return bombButton.$("span.badge");
    }

    /**
     * Devolve uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return a célula
     */
    public SelenideElement opponentCell(int row, int column) {
        return $("table[id^='board_ai'] td.cell-" + row + "-" + column);
    }

    /**
     * Dispara sobre uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return este ecrã
     */
    public GamePage attack(int row, int column) {
        opponentCell(row, column).click();
        return this;
    }

    /**
     * Seleciona a bomba na barra de armas.
     *
     * @return este ecrã
     */
    public GamePage selectBomb() {
        bombButton.click();
        return this;
    }
}
