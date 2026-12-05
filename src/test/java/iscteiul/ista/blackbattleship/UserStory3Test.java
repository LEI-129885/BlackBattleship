package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 3 ({@code UserStoryTest3}).
 *
 * <p>Valida a navegação até à loja ("Shop"), a entrada nas secções de Emojis e Monsters
 * e o regresso à página principal da loja, utilizando a Page Object Class {@link UserStory3}.</p>
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3Page;

    /**
     * Inicializa o {@link ChromeDriver} e a instância da Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory3Page = new UserStory3(driver);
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
     * Testa a navegação pela loja entre as secções de Emojis e Monsters com regresso à loja.
     */
    @Test
    public void testNavegarNaLoja() {
        userStory3Page.abrirPaginaBatalhaNaval();
        userStory3Page.aceitarConsentimentoSeExistir();
        userStory3Page.abrirMenuLateral();
        userStory3Page.abrirLoja();

        assertTrue(
                userStory3Page.obterUrlAtual().contains("/en/shop"),
                "O URL deve conter '/en/shop' ao abrir a loja."
        );

        userStory3Page.acederSeccaoEmojis();
        userStory3Page.voltarParaLoja();

        userStory3Page.acederSeccaoMonsters();
        userStory3Page.voltarParaLoja();

        assertTrue(
                userStory3Page.obterUrlAtual().contains("/en/shop"),
                "Deve regressar à página principal da loja ('/en/shop')."
        );
    }
}
