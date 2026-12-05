package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 2 ({@code UserStoryTest2}).
 *
 * <p>Valida o acesso ao histórico de partidas ("History") através do menu lateral
 * da página da Batalha Naval e a seleção de uma partida, utilizando a Page Object Class
 * {@link UserStory2}.</p>
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2Page;

    /**
     * Inicializa o {@link ChromeDriver} e a instância da Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory2Page = new UserStory2(driver);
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
     * Testa o fluxo completo de navegação até ao histórico de partidas e seleção de um registo.
     */
    @Test
    public void testConsultarHistoricoDePartidas() {
        userStory2Page.abrirPaginaBatalhaNaval();
        userStory2Page.abrirMenuLateral();
        userStory2Page.clicarEmHistory();

        assertTrue(
                userStory2Page.obterUrlAtual().contains("history"),
                "O URL deve conter 'history' após aceder ao histórico."
        );

        userStory2Page.selecionarPartidaNoHistorico();
    }
}