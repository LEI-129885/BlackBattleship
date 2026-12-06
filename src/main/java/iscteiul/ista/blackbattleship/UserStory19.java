package iscteiul.ista.blackbattleship;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object for User Story 19.
 * Allows a player to configure a game with a friend.
 */
public class UserStory19 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By friendSettingsButton = By.cssSelector("app-game-landing app-juicy-button:nth-child(1) " + "button button:has(svg[data-icon='gear'])");
    private final By customOptionsButton = By.xpath("//div[contains(@class,'mat-mdc-select')]" + "[.//div[contains(.,'Time per turn:')]" + " and .//div[contains(.,'Minutes per player:')]]" + "//button[normalize-space()='Custom options']");
    private final By settingsDialog = By.cssSelector("app-game-settings-dialog");
    private final By timePerTurnDropdown = By.xpath("//mat-select[.//span[contains(normalize-space(), 'seconds')]]");
    private final By minutesPerPlayerDropdown = By.cssSelector("mat-select[name='timerTimeoutSelector']");
    private final By saveSettingsButton = By.xpath("//button[.//span[normalize-space()='Save settings']]");

    /**
     * Constructor of the UserStory19 page object.
     *
     * @param driver Selenium WebDriver instance
     */
    public UserStory19(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Opens the Battleship page and handles the cookie consent prompt.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
        By declineCookieButton = By.xpath("//button[.//p[normalize-space()='Do not consent']]");
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.elementToBeClickable(declineCookieButton)).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // Cookie consent was not displayed
        }
        wait.until(ExpectedConditions.elementToBeClickable(friendSettingsButton));
    }

    /**
     * Opens the friend game settings information panel.
     */
    public void openFriendSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(friendSettingsButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(.,'Time per turn:') and contains(.,'Minutes per player:')]")));
        pauseBetweenActions();
    }

    /**
     * Opens the custom options section.
     */
    public void selectCustomOptions() {
        wait.until(ExpectedConditions.elementToBeClickable(customOptionsButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(settingsDialog));
        wait.until(ExpectedConditions.elementToBeClickable(timePerTurnDropdown));
        wait.until(ExpectedConditions.elementToBeClickable(minutesPerPlayerDropdown));
        pauseBetweenActions();
    }

    /**
     * Selects 10 seconds as the time per turn.
     */
    public void selectTimePerTurn() {
        wait.until(ExpectedConditions.elementToBeClickable(timePerTurnDropdown)).click();
        By tenSecondsOption = By.xpath("//mat-option[contains(normalize-space(), '10 seconds')]");
        wait.until(ExpectedConditions.elementToBeClickable(tenSecondsOption)).click();
        pauseBetweenActions();
    }

    /**
     * Selects 5 minutes as the time allowed per player.
     */
    public void selectMinutesPerPlayer() {
        wait.until(ExpectedConditions.elementToBeClickable(minutesPerPlayerDropdown)).click();
        By fiveMinutesOption = By.xpath("//mat-option[contains(normalize-space(), '5 minutes')]");
        wait.until(ExpectedConditions.elementToBeClickable(fiveMinutesOption)).click();
        pauseBetweenActions();
    }

    /**
     * Saves the selected game settings and automatically closes the configuration dialog.
     */
    public void saveSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(saveSettingsButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(settingsDialog));
        pauseBetweenActions();
    }

    /**
     * Reopens the friend game settings panel to verify the saved configuration.
     */
    public void reopenFriendSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(friendSettingsButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(.), 'Time per turn:')" + " and contains(normalize-space(.), 'Minutes per player:')" + " and contains(normalize-space(.), 'Who plays first?')]")));
        pauseBetweenActions();
    }

    /**
     * Reads the settings information displayed after saving.
     *
     * @return the text displayed in the settings information panel
     */
    public String getSettingsInformation() {
        By settingsInformation = By.xpath("//*[contains(normalize-space(.), 'Time per turn:')" + " and contains(normalize-space(.), 'Minutes per player:')" + " and contains(normalize-space(.), 'Who plays first?')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(settingsInformation)).getText();
    }

    /**
     * Checks whether the time per turn has been saved correctly.
     *
     * @return true if the displayed time per turn is 10 seconds
     */
    public boolean isTimePerTurnSaved() {
        return getSettingsInformation().contains("10 seconds");
    }

    /**
     * Checks whether the minutes per player have been saved correctly.
     *
     * @return true if the displayed time per player is 5 minutes
     */
    public boolean areFiveMinutesPerPlayerSaved() {
        return getSettingsInformation().contains("5 minutes");
    }

    /**
     * Checks whether the first player setting remains Random.
     *
     * @return true if the displayed first player is Random
     */
    public boolean isRandomFirstPlayerSaved() {
        return getSettingsInformation().contains("Random");
    }

    /**
     * Pauses briefly to make interactions more similar to human usage.
     */
    private void pauseBetweenActions() {
        try {
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Execution was interrupted.", e);
        }
    }
}