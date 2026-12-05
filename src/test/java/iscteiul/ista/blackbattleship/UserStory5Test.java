package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 5 ({@code UserStoryTest5}).
 *
 * <p>Valida o fluxo de iniciar uma partida contra o robot ("Play vs Robot"),
 * introduzindo o nickname do jogador e avançando para a partida, utilizando
 * a Page Object Class {@link UserStory5}.</p>
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 userStory5Page;

    /**
     * Inicializa o {@link ChromeDriver} e a instância da Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory5Page = new UserStory5(driver);
    }

    /**
     * Encerra a sessão do browser após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o acesso ao modo Play vs Robot, o preenchimento do nickname e o início da partida.
     */
    @Test
    public void testJogarContraRobot() {
        userStory5Page.abrirPaginaBatalhaNaval();
        userStory5Page.aceitarConsentimentoSeExistir();
        userStory5Page.clicarPlayVsRobot();
        userStory5Page.introduzirNickname("laraf_129896");
        userStory5Page.confirmarNickname();
        userStory5Page.iniciarPartidaContraRobot();

        assertTrue(
                userStory5Page.obterUrlAtual().contains("papergames.io"),
                "O browser deve permanecer na plataforma PaperGames após iniciar a partida."
        );
    }
}
