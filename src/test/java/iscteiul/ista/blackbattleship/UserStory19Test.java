package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * JUnit tests for User Story 19.
 * Tests whether a player can configure and save the settings for a game with a friend.
 */
public class UserStory19Test {

    private WebDriver driver;
    private UserStory19 page;

    /**
     * Initializes the browser and the Page Object before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory19(driver);
    }

    /**
     * Tests whether custom game settings can be configured and saved.
     */
    @Test
    public void testConfigureGameWithFriend() {
        page.openPage();
        page.openFriendSettings();
        page.selectCustomOptions();
        page.selectTimePerTurn();
        page.selectMinutesPerPlayer();
        page.saveSettings();
        page.reopenFriendSettings();
        assertTrue(page.isTimePerTurnSaved(), "The saved time per turn should be 10 seconds.");
        assertTrue(page.areFiveMinutesPerPlayerSaved(), "The saved time per player should be 5 minutes.");
        assertTrue(page.isRandomFirstPlayerSaved(), "The first player setting should remain Random.");
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}