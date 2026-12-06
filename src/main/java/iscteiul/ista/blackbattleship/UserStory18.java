package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for User Story 18.
 * Allows the player to consult another player's profile.
 */
public class UserStory18 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playerName = By.cssSelector(".item:nth-child(1) .text-truncate");
    private final By profilePanel = By.xpath("//header[.//h1 and .//img[@alt='avatar image'] and .//button[@aria-label='Close']]");

    /**
     * Constructor of the UserStory18 page object.
     *
     * @param driver the Selenium WebDriver
     */
    public UserStory18(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the Battleship homepage.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
        declineCookieConsentIfPresent();
    }

    /**
     * Declines cookie consent if the popup is displayed.
     */
    private void declineCookieConsentIfPresent() {
        By declineButton = By.xpath("//button[.//p[normalize-space()='Do not consent']]");
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.elementToBeClickable(declineButton)).click();
        } catch (org.openqa.selenium.TimeoutException e) {
            // Cookie consent popup was not displayed
        }
    }

    /**
     * Selects another player's name to open their profile.
     */
    public void openPlayerProfile() {
        WebElement player = wait.until(ExpectedConditions.elementToBeClickable(playerName));
        player.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(profilePanel));
        pauseAfterProfileOpens();
    }

    /**
     * Checks whether the player's profile is displayed.
     *
     * @return true if the profile panel is displayed
     */
    public boolean isProfileDisplayed() {
        try {
            WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(profilePanel));
            return profile.isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    /**
     * Pauses briefly after the profile opens so it remains visible.
     */
    private void pauseAfterProfileOpens() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Execution was interrupted.", e);
        }
    }
}