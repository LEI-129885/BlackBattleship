package iscteiul.ista.blackbattleship.matchandlobby.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.matchandlobby.pages.BasePage;
import iscteiul.ista.blackbattleship.matchandlobby.pages.LobbyPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Configuração comum dos testes da test suite "Match and Lobby".
 * <p>
 * Antes de cada teste abre a página da Batalha Naval e recusa os cookies;
 * depois de cada teste fecha o browser. Os passos do Selenide são enviados
 * para o Allure Report, com captura de ecrã quando um teste falha.
 *
 * @author Beatriz Afonso (122668)
 */
@Epic("Batalha Naval — testes de aceitação")
@Feature("Match and Lobby")
@Owner("Beatriz Afonso (122668)")
public abstract class BaseTest {

    /** Nickname usado nos testes. */
    protected static final String NICKNAME = "teste";

    /** Página inicial, aberta antes de cada teste. */
    protected LobbyPage lobby;

    /** Configura o Selenide e liga-o ao Allure Report. */
    @BeforeAll
    public static void configure() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Abre a página da Batalha Naval e recusa os cookies. */
    @BeforeEach
    public void openLobby() {
        lobby = open(BasePage.BATTLESHIP_URL, LobbyPage.class);
        lobby.rejectCookies();
    }

    /** Fecha o browser. */
    @AfterEach
    public void closeBrowser() {
        closeWebDriver();
    }
}
