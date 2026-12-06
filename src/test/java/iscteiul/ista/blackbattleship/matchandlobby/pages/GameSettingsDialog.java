package iscteiul.ista.blackbattleship.matchandlobby.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.page;

/**
 * Página-objeto da janela de definições (⚙) de uma partida (US6).
 * <p>
 * A janela tem três listas: o jogo (já escolhido na Batalha Naval),
 * "Time per turn" e "Minutes per player". Cada lista é encontrada pelo
 * texto que tem antes dela, e não pela posição.
 *
 * @author Beatriz Afonso (122668)
 */
public class GameSettingsDialog extends BasePage {

    /** A janela de definições. */
    @FindBy(css = "app-game-settings-dialog")
    private SelenideElement dialog;

    /** Botão "Custom options". */
    @FindBy(xpath = "//app-game-settings-dialog//button[contains(.,'Custom options')]")
    private SelenideElement customOptionsButton;

    /** Lista "Time per turn". */
    @FindBy(xpath = "//app-game-settings-dialog//*[contains(text(),'Time per turn')]/following::mat-select[1]")
    private SelenideElement timePerTurnSelect;

    /** Lista "Minutes per player". */
    @FindBy(xpath = "//app-game-settings-dialog//*[contains(text(),'Minutes per player')]/following::mat-select[1]")
    private SelenideElement minutesPerPlayerSelect;

    /** Botão "Save settings". */
    @FindBy(xpath = "//app-game-settings-dialog//button[contains(.,'Save settings')]")
    private SelenideElement saveButton;

    /**
     * Escolhe as opções personalizadas.
     *
     * @return esta janela
     */
    public GameSettingsDialog chooseCustomOptions() {
        dialog.shouldBe(visible);
        customOptionsButton.click();
        return this;
    }

    /**
     * Escolhe o tempo por jogada.
     *
     * @param option texto da opção, por exemplo "30 seconds"
     * @return esta janela
     */
    public GameSettingsDialog selectTimePerTurn(String option) {
        timePerTurnSelect.click();
        selectOption(option);
        return this;
    }

    /**
     * Escolhe os minutos por jogador.
     *
     * @param option texto da opção, por exemplo "5 minutes"
     * @return esta janela
     */
    public GameSettingsDialog selectMinutesPerPlayer(String option) {
        minutesPerPlayerSelect.click();
        selectOption(option);
        return this;
    }

    /**
     * Guarda as definições e volta à página inicial.
     *
     * @return a página inicial
     */
    public LobbyPage save() {
        saveButton.click();
        dialog.should(disappear);
        return page(LobbyPage.class);
    }

    /**
     * Escolhe uma opção da lista aberta pelo texto exato
     * (para "5 minutes" não apanhar "15 minutes").
     *
     * @param option texto da opção
     */
    private void selectOption(String option) {
        SelenideElement element = $x("//mat-option[normalize-space(.)='" + option + "']");
        element.click();
        element.should(disappear);
    }
}
