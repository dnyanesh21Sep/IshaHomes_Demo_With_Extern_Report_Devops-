package pages;

// Apache commons for file handling
import org.apache.commons.io.FileUtils;

// Selenium imports
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Java imports
import java.io.File;
import java.time.Duration;

/*
 * Page Object for Contact Us page
 * Handles navigation and email capture
 */
public class ContactUsPage
{
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor initializes driver and wait
    public ContactUsPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /*
     * Clicks on Contact Us link and returns the URL
     */
    public String ClickOnContact() {

        // Locator for Contact Us
        By contactUsLocator = By.xpath("//span[@class='elementor-icon-list-text' and text()='Contact Us']");

        // Wait for element presence
        WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement contactBtn = localWait.until(ExpectedConditions.presenceOfElementLocated(contactUsLocator));

        // Scroll element into view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", contactBtn);

        String contactUrl = "";

        try {
            contactBtn.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", contactBtn);
        }

// Capture URL AFTER the try/catch, regardless of which click worked
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.urlContains("contact"));
            contactUrl = driver.getCurrentUrl();
        } catch (Exception e) {
            contactUrl = driver.getCurrentUrl();
        }
        return contactUrl;
    }
    /*
     * Captures screenshot of email element
     * Returns email text
     */
    public String captureAndGetEmail()
    {
        String emailText = "";
        try {
            WebElement email = driver.findElement(By.linkText("marketing@ishahomes.com"));

            // Take screenshot of email element
            TakesScreenshot ts = (TakesScreenshot) email;
            File sourceFile = ts.getScreenshotAs(OutputType.FILE);

            // Destination path
            File destinationFile = new File(
                    "C:\\Users\\2478588\\OneDrive - Cognizant\\Desktop\\Interim_Project\\IshaHomes_Demo\\src\\test\\Screenshort\\email.png"
            );

            FileUtils.copyFile(sourceFile, destinationFile);
            emailText = email.getText();
            System.out.println(emailText);
        } catch (Exception e) {
            // Exception ignored
        }
        return emailText;
    }
}