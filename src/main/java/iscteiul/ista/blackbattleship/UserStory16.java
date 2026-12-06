package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for User Story 16.
 * Provides operations to access and consult the Battleship FAQ section.
 */
public class UserStory16 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By faqHeading = By.xpath("//*[normalize-space()='Frequently asked questions']");

    /**
     * Constructor of the UserStory16 page object.
     *
     * @param driver Selenium WebDriver instance
     */
    public UserStory16(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the Battleship homepage.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Scrolls to the FAQ section.
     */
    public void scrollToFAQ() {
        WebElement faq = wait.until(ExpectedConditions.presenceOfElementLocated(faqHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", faq);
        wait.until(ExpectedConditions.visibilityOf(faq));
    }

    /**
     * Checks whether the FAQ heading is displayed.
     *
     * @return true if the FAQ heading is visible
     */
    public boolean isFAQDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(faqHeading)).isDisplayed();
    }
}