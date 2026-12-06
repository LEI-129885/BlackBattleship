package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 11:
 * Consultar as regras e instruções do jogo Batalha Naval na plataforma PaperGames.
 */
public class UserStory11 {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador da secção de regras e instruções do jogo. */
    private final By rulesSectionHeading = By.cssSelector(".cms-content > h2:nth-child(2)");

    /**
     * Construtor da classe Page Object para a User Story 11.
     *
     * @param driver instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página do jogo Batalha Naval e define a dimensão da janela do browser.
     */
    public void openPage() {
        driver.get(PAGE_URL);
        driver.manage().window().setSize(new Dimension(947, 680));
    }

    /**
     * Desloca a página até à secção de regras e instruções do jogo e clica no respetivo título.
     */
    public void openRulesSection() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(rulesSectionHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", heading);
        wait.until(ExpectedConditions.elementToBeClickable(heading)).click();
    }

    /**
     * Verifica se a secção de regras e instruções está visível na página.
     *
     * @return {@code true} se o título da secção de regras estiver visível; {@code false} caso contrário.
     */
    public boolean isRulesSectionDisplayed() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(rulesSectionHeading));
        return heading.isDisplayed();
    }
}