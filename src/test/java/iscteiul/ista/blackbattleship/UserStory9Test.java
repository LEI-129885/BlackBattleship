package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (caixa-preta) da User Story 9 — Convidar um amigo para jogar.
 * <p>
 * Cenário gravado no Selenium IDE (TestSuite_122668.side, UserStoryTest9):
 * escolher "Play with a friend", verificar que é mostrado um link de convite
 * para a sala criada e copiá-lo. Como o código da sala muda em cada jogo, o
 * teste verifica o formato do link e não o código exato.
 *
 * @author Beatriz Afonso (122668)
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 page;

    /** Abre o Chrome na página da Batalha Naval antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        page = new UserStory9(driver);
        page.open();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Escolhe jogar com um amigo e verifica que o link de convite tem o
     * formato https://papergames.io/en/r/&lt;código&gt;, que aponta para a sala
     * aberta no browser e que pode ser copiado.
     */
    @Test
    @DisplayName("US9 - Convidar um amigo para jogar")
    public void inviteFriend() {
        page.playWithFriend("teste");

        String link = page.getInviteLink();
        assertTrue(link.matches("https://papergames\\.io/en/r/\\S+"),
                "O link de convite não tem o formato esperado: " + link);

        String roomCode = page.getRoomCode();
        assertTrue(link.contains("/r/" + roomCode),
                "O link (" + link + ") devia apontar para a sala aberta (" + roomCode + ")");

        page.copyInviteLink();
        assertTrue(page.isLinkCopied(), "O link devia ter sido copiado");
    }
}
