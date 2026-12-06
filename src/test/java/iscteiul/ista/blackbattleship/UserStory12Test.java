package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 12:
 * Valida a alteração do idioma da interface na plataforma PaperGames.
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 userStory12;

    /**
     * Inicializa o WebDriver do Chrome e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory12 = new UserStory12(driver);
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
     * Testa o fluxo completo de abertura das definições e alteração do idioma.
     *
     * @throws InterruptedException se a pausa de visualização for interrompida.
     */
    @Test
    public void testChangeInterfaceLanguage() throws InterruptedException {
        userStory12.openPage();
        Thread.sleep(1000);
        String initialUrl = userStory12.getCurrentUrl();

        userStory12.openSettingsMenu();
        Thread.sleep(1000);

        userStory12.openLanguageSelector();
        Thread.sleep(1000);

        userStory12.selectNewLanguage();
        Thread.sleep(1500);
        String updatedUrl = userStory12.getCurrentUrl();

        assertNotEquals(initialUrl, updatedUrl,
                "O URL deveria ter mudado após a alteração do idioma da interface.");
    }
}