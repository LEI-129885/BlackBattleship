package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit correspondente à User Story 4 ({@code UserStoryTest4}).
 *
 * <p>Valida o acesso à criação de torneio, o preenchimento do nome do torneio e a alteração
 * do modo para Bracket, utilizando a Page Object Class {@link UserStory4}.</p>
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4Page;

    /**
     * Inicializa o {@link ChromeDriver} e a instância da Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory4Page = new UserStory4(driver);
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
     * Testa a abertura da criação de torneio, o preenchimento do nome e a escolha do modo Bracket.
     */
    @Test
    public void testCriarTorneioConfigurarNomeEModo() {
        String nomeEsperado = "Torneio Teste";

        userStory4Page.abrirPaginaBatalhaNaval();
        userStory4Page.aceitarConsentimentoSeExistir();
        userStory4Page.clicarCriarTorneio();
        userStory4Page.preencherNomeTorneio(nomeEsperado);
        userStory4Page.alterarModoTorneioParaBracket();

        assertEquals(
                nomeEsperado,
                userStory4Page.obterNomeTorneio(),
                "O nome do torneio deve corresponder ao valor introduzido."
        );
    }
}
