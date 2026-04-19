package pages;

// Selenium imports
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Java import
import java.time.Duration;

/*
 * Page Object for landing page
 * Handles live chat popup
 */
public class LandingPage
{
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor initializes driver and wait
    public LandingPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /*
     * Closes the live chat popup if present
     */
    public void handleLiveChat() {
        try {
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//b[normalize-space()='-']")
                    )
            );
            closeBtn.click();
            System.out.println("Live chat closed ");
        } catch (Exception e) {
            System.out.println("Live chat not closed. Skipping ");
        }
    }
}