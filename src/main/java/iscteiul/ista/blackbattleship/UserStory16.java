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
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Opens the Battleship homepage and handles the cookie consent prompt.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
        By declineCookieButton = By.xpath("//button[.//p[normalize-space()='Do not consent']]");
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.elementToBeClickable(declineCookieButton)).click();
            pauseBetweenActions();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // Cookie consent was not displayed
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(faqHeading));
    }

    /**
     * Scrolls to the FAQ section and waits until it is in the viewport.
     */
    public void scrollToFAQ() {
        WebElement faq = wait.until(ExpectedConditions.presenceOfElementLocated(faqHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", faq);
        wait.until(driver -> {
            Object result = ((JavascriptExecutor) driver).executeScript(
                    "const rect = arguments[0].getBoundingClientRect();" +
                            "return rect.top >= 0 && rect.bottom <= window.innerHeight;",
                    faq
            );
            return Boolean.TRUE.equals(result);
        });
        pauseBetweenActions();
    }

    /**
     * Checks whether the FAQ heading is visible in the browser viewport.
     *
     * @return true if the FAQ heading is visible
     */
    public boolean isFAQDisplayed() {
        WebElement faq = wait.until(ExpectedConditions.visibilityOfElementLocated(faqHeading));
        Object result = ((JavascriptExecutor) driver).executeScript(
                "const rect = arguments[0].getBoundingClientRect();" +
                        "return rect.top >= 0 && rect.bottom <= window.innerHeight;",
                faq
        );
        return Boolean.TRUE.equals(result);
    }

    /**
     * Pauses briefly to make interactions more similar to human usage.
     */
    private void pauseBetweenActions() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Execution was interrupted.", e);
        }
    }
}