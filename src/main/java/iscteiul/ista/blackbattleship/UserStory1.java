package iscteiul.ista.blackbattleship;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Classe Page Object correspondente à User Story 1:
 * Consultar os guias de jogos da plataforma PaperGames a partir da página da Batalha Naval.
 *
 * <p>Encapsula os localizadores CSS/XPath e as interações com os elementos da página.</p>
 */
public class UserStory1 {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By menuLateralBtn = By.xpath("//span/button/span[3]");
    private final By gameGuidesOption = By.xpath("//span[contains(.,'Game guides')]");
    private final By pageTitle = By.cssSelector("h1");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} utilizada para controlar o browser.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página da Batalha Naval e define a dimensão da janela conforme gravado no cenário.
     */
    public void abrirPaginaBatalhaNaval() {
        driver.get(URL_BATTLESHIP);
        driver.manage().window().setSize(new Dimension(712, 877));
        pausar(1000);
    }

    /**
     * Clica no botão do menu lateral para expandir as opções de navegação.
     */
    public void abrirMenuLateral() {
        WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(menuLateralBtn));
        menuBtn.click();
        pausar(1000);
    }

    /**
     * Clica na opção "Game guides" no menu lateral e muda o foco para a nova aba aberta.
     */
    public void clicarGameGuidesEMudarDeAba() {
        String abaOriginal = driver.getWindowHandle();
        Set<String> abasAntes = driver.getWindowHandles();

        WebElement guidesLink = wait.until(ExpectedConditions.elementToBeClickable(gameGuidesOption));
        guidesLink.click();

        // Aguarda que a nova aba seja aberta
        wait.until(d -> d.getWindowHandles().size() > abasAntes.size());

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(abaOriginal)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        pausar(1000);
    }

    /**
     * Obtém o texto do título principal ({@code <h1>}) da página atual.
     *
     * @return texto do título apresentado na página dos guias de jogo.
     */
    public String obterTituloPagina() {
        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
        return titulo.getText().trim();
    }

    /**
     * Introduz uma pequena pausa para tornar a execução semelhante à navegação humana.
     *
     * @param milissegundos tempo de espera em milissegundos.
     */
    private void pausar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}