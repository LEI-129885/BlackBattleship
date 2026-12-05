package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit correspondente à User Story 1 ({@code UserStoryTest1}).
 *
 * <p>Valida o acesso à página de guias de jogo ("Game Guides") através do menu lateral
 * da página da Batalha Naval, utilizando a Page Object Class {@link UserStory1}.</p>
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1Page;

    /**
     * Inicializa o {@link ChromeDriver} e a instância da Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory1Page = new UserStory1(driver);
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
     * Testa o fluxo completo de navegação até aos guias de jogo e verifica o título da página.
     */
    @Test
    public void testConsultarGuiasDeJogo() {
        userStory1Page.abrirPaginaBatalhaNaval();
        userStory1Page.abrirMenuLateral();
        userStory1Page.clicarGameGuidesEMudarDeAba();

        String tituloObtido = userStory1Page.obterTituloPagina();
        assertEquals("Game Guides", tituloObtido, "O título da página deve ser 'Game Guides'.");
    }
}