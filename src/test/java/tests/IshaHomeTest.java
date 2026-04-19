package tests;
// Extent Report imports for reporting
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
// Apache commons for file operations
import org.apache.commons.io.FileUtils;
// Selenium imports
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

// TestNG imports
import org.testng.Assert;
import org.testng.annotations.*;

// Page Object imports
import pages.CompletedProjectPage;
import pages.ContactUsPage;
import pages.LandingPage;

// Utility class imports
import utils.BrowserImpl;
import utils.ObjectReader;

// Java imports
import java.io.File;
import java.io.IOException;
import java.time.Duration;

/*
 * Test class for validating Isha Homes website flow
   Includes landing page, completed projects, contact page validation
 */
public class IshaHomeTest {

    // WebDriver reference
    WebDriver driver;

    // Browser utility object
    BrowserImpl browser = new BrowserImpl();

    // Page Object references
    LandingPage landingPage;
    CompletedProjectPage completeproject;
    ContactUsPage contact;

    // Extent Report objects
    ExtentReports extent;
    ExtentTest test;

    /*
       This method runs once before all test methods
       Used to launch browser, initialize pages, and setup reports
     */
    @BeforeClass
    public void setUp() throws InterruptedException {

        // Launch browser with URL from Object Repository
        driver = browser.iniBrowser(ObjectReader.get("Url"));

        // Implicit wait for element loading
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Initialize page objects
        landingPage = new LandingPage(driver);
        completeproject = new CompletedProjectPage(driver);
        contact = new ContactUsPage(driver);

        // Initialize Extent Reports
        extent = new ExtentReports();

        // Set report output location
        ExtentSparkReporter spark =
                new ExtentSparkReporter("reports/ExtentReport.html");

        extent.attachReporter(spark);
    }

    /*
       Helper utility method to capture screenshots
       Returns relative screenshot path for Extent Report
     */
    public String captureScreenshot(String name) {

        // Construct screenshot file path
        String path = System.getProperty("user.dir")
                + "/reports/screenshots/" + name + ".png";

        // Take screenshot
        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        try {
            // Copy screenshot to destination folder
            FileUtils.copyFile(src, new File(path));

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Return relative path for report visibility
        return "screenshots/" + name + ".png";
    }

    /*
       Test to verify landing page functionality
       Handles live chat popup and captures screenshot
     */
    @Test
    public void verifyCompletedProject() throws InterruptedException {

        // Create test entry in report
        test = extent.createTest("Landing Page Verification");

        // Handle live chat popup if present
        landingPage.handleLiveChat();
        Thread.sleep(3000);

        // Capture landing page screenshot
        String screenshotPath = captureScreenshot("LandingPage");

        // Log step with screenshot in report
        test.pass("Landing Page Loaded",
                MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
    }
    /*
      Test to navigate to Completed Projects page
      Depends on successful landing page verification

     */
    @Test(dependsOnMethods = "verifyCompletedProject")
    public void ClickOnCompleterProject() {

        test = extent.createTest("Navigate to Completed Projects");

        try {
            // Expected completed projects URL
            String expectedUrl =
                    "https://ishahomes.com/completed-projects/";

            // Click menu and fetch actual URL
            String completedProjectUrl =
                    completeproject.clickCompltedProjects();

            // Validate navigation
            Assert.assertEquals(expectedUrl, completedProjectUrl);
            Thread.sleep(2000);

            // Capture screenshot
            String screenshotPath =
                    captureScreenshot("CompletedProjectsPage");

            // Log success in report
            test.pass("Completed Projects Page Loaded",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        } catch (InterruptedException e) {

            // Log failure in report
            test.fail("Navigation failed: " + e.getMessage());
        }
    }
    /*
       Test to verify count of completed projects
       Depends on successful navigation to Completed Projects page
     */
    @Test(dependsOnMethods = "ClickOnCompleterProject")
    public void countCompletedProjects() {

        test = extent.createTest("Count Projects");

        // Expected completed project count
        int expCount = 27;

        // Fetch actual project count
        int actualCount =
                completeproject.getCountOfCompletedProjects();

        // Validate count
        Assert.assertEquals(expCount, actualCount);

        // Log success
        test.pass("Count verified: " + actualCount);
    }

    /*
     * Test to scroll down completed projects page
     */
    @Test(dependsOnMethods = "countCompletedProjects")
    public void ScrollDown() {

        test = extent.createTest("Scroll Down");

        // Scroll to page bottom
        completeproject.scrollDown();

        // Log success
        test.pass("Scrolled down successfully");
    }

    /*
     * Test to navigate to Contact Us page
     */
    @Test(dependsOnMethods = "ScrollDown")
    public void ClickOnContactUs() {

        test = extent.createTest("Contact Us Page");

        // Expected Contact Us URL
        String expUrl =
                "https://ishahomes.com/contact-us/";

        // Fetch actual URL after click
        String actualUrl =
                contact.ClickOnContact().toString().trim();

        // Validate navigation
        Assert.assertEquals(expUrl, actualUrl);

        // Capture screenshot
        String screenshotPath =
                captureScreenshot("ContactUsPage");

        // Log success
        test.pass("Contact Us Page Loaded",
                MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
    }

    /*
     * Test to validate marketing email ID on Contact Us page
     */
    @Test(dependsOnMethods = "ClickOnContactUs")
    public void verifyEmailDetails() {

        test = extent.createTest("Verify Email");

        // Capture email text
        String email = contact.captureAndGetEmail();

        // Validate email text
        Assert.assertEquals(email,
                "marketing@ishahomes.com",
                "Email text mismatch!");

        // Log success
        test.pass("Email verified: " + email);
    }
    /*
     * This method runs after all test methods
     * Used to flush reports and close browser
     */
    @AfterClass
    public void tearDown() {

        // Save extent report
        extent.flush();
        // Close browser
        browser.closeBrowser();
    }
}
