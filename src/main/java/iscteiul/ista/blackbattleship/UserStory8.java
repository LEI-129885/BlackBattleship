package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object do ecrã de jogo da Batalha Naval (papergames.io) para a
 * User Story 8 — Usar uma arma especial.
 * <p>
 * Estende {@link UserStory7}, que já sabe iniciar uma partida contra o robot
 * e disparar sobre uma célula, e acrescenta a barra de armas
 * ({@code div#player_weapons}). Cada arma é um {@code button.weapon-button};
 * a arma escolhida tem a classe {@code is-selected} e o número de usos
 * disponíveis está num {@code span.badge}.
 * <p>
 * page_url = https://papergames.io/en/battleship
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory8 extends UserStory7 {

    /** Botão da bomba: a arma especial cuja imagem tem alt="missile". */
    @FindBy(xpath = "//div[@id='player_weapons']/button[.//img[@alt='missile']]")
    private WebElement bombButton;

    /** Contador de usos da bomba. */
    @FindBy(xpath = "//div[@id='player_weapons']/button[.//img[@alt='missile']]//span[contains(@class,'badge')]")
    private WebElement bombBadge;

    /**
     * Cria o Page Object e inicializa os elementos com o PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory8(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /** Seleciona a bomba na barra de armas. */
    public void selectBomb() {
        clickWhenReady(bombButton);
    }

    /**
     * Indica se a bomba está selecionada (classe is-selected).
     *
     * @return true se a bomba for a arma selecionada
     */
    public boolean isBombSelected() {
        return bombButton.getAttribute("class").contains("is-selected");
    }

    /**
     * Devolve o número de bombas disponíveis.
     *
     * @return o valor do contador da bomba
     */
    public int getBombCount() {
        wait.until(ExpectedConditions.visibilityOf(bombBadge));
        return Integer.parseInt(bombBadge.getText().trim());
    }

    /**
     * Espera até o contador da bomba mostrar o valor indicado.
     *
     * @param expected número de bombas esperado
     * @return true quando o contador mostra esse valor
     */
    public boolean waitForBombCount(int expected) {
        return wait.until(ExpectedConditions.textToBePresentInElement(bombBadge, String.valueOf(expected)));
    }
}
