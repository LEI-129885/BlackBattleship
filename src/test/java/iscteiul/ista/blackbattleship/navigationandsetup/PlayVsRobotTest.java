package iscteiul.ista.blackbattleship.navigationandsetup;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.navigationandsetup.pages.PlayVsRobotPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe de testes JUnit 5 correspondente à User Story 5 (Play vs Robot) em Selenide.
 */
public class PlayVsRobotTest {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";
    private PlayVsRobotPage playVsRobotPage;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "712x877";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        playVsRobotPage = open(URL_BATTLESHIP, PlayVsRobotPage.class);
        playVsRobotPage.aceitarConsentimentoSeExistir();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    public void testJogarContraRobot() {
        playVsRobotPage.clicarPlayVsRobot();
        playVsRobotPage.introduzirNickname("laraf_129896");
        playVsRobotPage.confirmarNickname();
        playVsRobotPage.iniciarPartidaContraRobot();
        playVsRobotPage.validarUrlContem("papergames.io");
    }
}