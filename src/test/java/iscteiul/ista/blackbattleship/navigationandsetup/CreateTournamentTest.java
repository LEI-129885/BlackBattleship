package iscteiul.ista.blackbattleship.navigationandsetup;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.navigationandsetup.pages.CreateTournamentPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe de testes JUnit 5 correspondente à User Story 4 (Create Tournament) em Selenide.
 */
public class CreateTournamentTest {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";
    private CreateTournamentPage createTournamentPage;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "712x877";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        createTournamentPage = open(URL_BATTLESHIP, CreateTournamentPage.class);
        createTournamentPage.aceitarConsentimentoSeExistir();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    public void testCriarTorneioConfigurarNomeEModo() {
        String nomeEsperado = "Torneio Teste";

        createTournamentPage.clicarCriarTorneio();
        createTournamentPage.preencherNomeTorneio(nomeEsperado);
        createTournamentPage.alterarModoTorneioParaBracket();
        createTournamentPage.validarNomeTorneio(nomeEsperado);
    }
}