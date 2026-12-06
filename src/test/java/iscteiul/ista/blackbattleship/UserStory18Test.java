package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit tests for User Story 18.
 * Tests whether a player can consult another player's profile.
 */
public class UserStory18Test {

    private WebDriver driver;
    private UserStory18 profilePage;

    /**
     * Initializes the browser and the Page Object before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        profilePage = new UserStory18(driver);
    }

    /**
     * Tests whether a player can open another player's profile.
     */
    @Test
    public void testConsultPlayerProfile() {
        profilePage.openPage();
        profilePage.openPlayerProfile();
        assertTrue(profilePage.isProfileDisplayed(), "The selected player's profile should be displayed.");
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