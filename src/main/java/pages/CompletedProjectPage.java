package pages;

// Selenium imports for locating elements, executing JS, and waits
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Imports for explicit wait handling
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Java utility imports
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Page Object class for Completed Projects page
 * Handles navigation, counting completed projects, and scrolling
 */
public class CompletedProjectPage
{
    // WebDriver instance used to interact with browser
    private WebDriver driver;

    // Explicit wait instance
    private WebDriverWait wait;

    // Constructor initializes WebDriver and WebDriverWait
    public CompletedProjectPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /*
     * Clicks on the Completed Projects menu
     * Returns the current URL after navigation
     */
    public String clickCompltedProjects() {

        // Locator for Completed Projects menu item
        By locator = By.xpath("//li[@id='menu-item-25810']//a[contains(@class,'nav-link')]");

        String currentUrl = "";

        // Wait until menu is clickable
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(locator));

        try {
            // Try normal Selenium click
            menu.click();
            currentUrl = driver.getCurrentUrl();
        } catch (Exception e) {
            // Fallback to JavaScript click if normal click fails
            System.out.println("Normal click failed or blocked, trying JavaScript click...");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", menu);
        }

        System.out.println("Navigation command executed.");
        return currentUrl;
    }

    /*
     * Finds and counts all visible completed project cards
     * Prints total count and first five project names
     */
    public int getCountOfCompletedProjects(){

        // Local explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait until the URL contains expected keyword
        wait.until(ExpectedConditions.urlContains("completed-projects"));

        // Locator for Completed Project cards
        By cardLocator = By.xpath("//div[@id='module_properties']/div[contains(@class,'item-listing-wrap')]");

        // Wait until cards are visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardLocator));

        // Fetch all cards
        List<WebElement> allCards = driver.findElements(cardLocator);

        // Filter only displayed cards
        List<WebElement> actualCards = allCards.stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());

        System.out.println("Total Number of Completed Projects : " + actualCards.size());
        System.out.println("Fist Five Projects Completed By IshaHomes : ");

        // Get only first five visible cards
        List<WebElement> firstFiveCards = allCards.stream()
                .filter(WebElement::isDisplayed)
                .limit(5)
                .collect(Collectors.toList());

        // Extract and print project names
        for (int i = 0; i < firstFiveCards.size(); i++) {
            String fullText = firstFiveCards.get(i).getText();

            // Split text to get project name
            String[] lines = fullText.split("\\n");
            String projectName = lines[lines.length - 1].trim();

            System.out.println("#" + (i + 1) + " Project Name : " + projectName);
        }
        return actualCards.size();
    }

    /*
     * Scrolls to the bottom of the page using JavaScript
     */
    public void scrollDown() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Scroll to bottom of the page
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            System.out.println("Scrolled to the end of the page successfully.");

            // Pause for visibility
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Could not scroll to bottom: " + e.getMessage());
        }
    }
}