package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da página da Batalha Naval (papergames.io) para a
 * User Story 6 — Configurar uma partida contra o robot.
 * <p>
 * Contém os localizadores e as operações sobre a página. Os testes
 * (classe {@code UserStory6Test}) só usam os métodos desta classe.
 * <p>
 * page_url = https://papergames.io/en/battleship
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory6 extends PaperGamesPage {

    /** Botão de definições (⚙) dentro do botão "Play vs robot". */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play vs robot')]/button/span[2]/button")
    private WebElement robotSettingsButton;

    /** Botão "Custom options" na janela de definições. */
    @FindBy(xpath = "//button[contains(.,'Custom options')]")
    private WebElement customOptionsButton;

    /**
     * Lista "Time per turn": a primeira lista que aparece depois do texto
     * "Time per turn" (a janela tem antes outra lista, a da escolha do jogo).
     */
    @FindBy(xpath = "//app-game-settings-dialog//*[contains(text(),'Time per turn')]/following::mat-select[1]")
    private WebElement timePerTurnSelect;

    /** Lista "Minutes per player": a primeira lista depois do texto "Minutes per player". */
    @FindBy(xpath = "//app-game-settings-dialog//*[contains(text(),'Minutes per player')]/following::mat-select[1]")
    private WebElement minutesPerPlayerSelect;

    /** Botão "Save settings" da janela de definições. */
    @FindBy(xpath = "//button[contains(.,'Save settings')]")
    private WebElement saveSettingsButton;

    /** Botão "Play vs robot" (o texto do botão, para não carregar no ⚙). */
    @FindBy(xpath = "//app-juicy-button[contains(.,'Play vs robot')]//span[contains(@class,'flex-grow-1')]")
    private WebElement playVsRobotButton;

    /** Caixa de texto do nickname, na janela de registo de convidado. */
    @FindBy(css = "app-guest-registration-dialog input")
    private WebElement nicknameInput;

    /** Relógio do jogador (o primeiro relógio do ecrã de jogo). */
    @FindBy(xpath = "(//app-timer)[1]")
    private WebElement playerTimer;

    /** Nome do adversário robot. */
    @FindBy(xpath = "//span[contains(.,'Paper Man')]")
    private WebElement robotName;

    /**
     * Cria o Page Object e inicializa os elementos com o PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory6(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /** Abre a página da Batalha Naval e recusa o aviso de cookies. */
    public void open() {
        openAndRejectCookies(BATTLESHIP_URL);
    }

    /** Abre as definições da partida contra o robot (⚙). */
    public void openRobotSettings() {
        clickWhenReady(robotSettingsButton);
    }

    /** Escolhe as opções personalizadas. */
    public void chooseCustomOptions() {
        clickWhenReady(customOptionsButton);
    }

    /**
     * Escolhe o tempo por jogada na lista "Time per turn".
     *
     * @param option texto da opção, por exemplo "30 seconds"
     */
    public void selectTimePerTurn(String option) {
        clickWhenReady(timePerTurnSelect);
        clickOption(option);
    }

    /**
     * Escolhe os minutos por jogador na lista "Minutes per player".
     *
     * @param option texto da opção, por exemplo "5 minutes"
     */
    public void selectMinutesPerPlayer(String option) {
        clickWhenReady(minutesPerPlayerSelect);
        clickOption(option);
    }

    /** Guarda as definições. */
    public void saveSettings() {
        clickWhenReady(saveSettingsButton);
    }

    /** Inicia uma partida contra o robot. */
    public void playVsRobot() {
        clickWhenReady(playVsRobotButton);
    }

    /**
     * Escreve o nickname do jogador e confirma com Enter.
     *
     * @param nickname o nickname a usar
     */
    public void enterNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.sendKeys(nickname);
        pause(1000);
        nicknameInput.sendKeys(Keys.ENTER);
    }

    /**
     * Devolve o tempo mostrado no relógio do jogador (ex.: "04:58").
     *
     * @return o texto do relógio do jogador
     */
    public String getPlayerTime() {
        wait.until(ExpectedConditions.visibilityOf(playerTimer));
        return playerTimer.getText().replaceAll("\\s", "");
    }

    /**
     * Devolve o nome do adversário.
     *
     * @return o nome do adversário mostrado no ecrã de jogo
     */
    public String getOpponentName() {
        wait.until(ExpectedConditions.visibilityOf(robotName));
        return robotName.getText().trim();
    }

    /**
     * Escolhe uma opção numa lista aberta. Usa o texto exato da opção
     * (normalize-space), para "5 minutes" não apanhar "15 minutes".
     *
     * @param option texto da opção
     */
    private void clickOption(String option) {
        WebElement element = driver.findElement(
                By.xpath("//mat-option[normalize-space(.)='" + option + "']"));
        clickWhenReady(element);
    }
}