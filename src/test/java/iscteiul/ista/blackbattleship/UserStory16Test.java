package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit tests for User Story 16.
 * Tests whether a player can access the Battleship FAQ section.
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 page;

    /**
     * Initializes the browser and the Page Object before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory16(driver);
    }

    /**
     * Tests whether the FAQ section can be accessed.
     */
    @Test
    public void testConsultFAQ() {
        page.openPage();
        page.scrollToFAQ();
        assertTrue(page.isFAQDisplayed(), "The FAQ section should be displayed.");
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