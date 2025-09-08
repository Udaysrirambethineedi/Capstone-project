package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class BaseTest {

    protected static WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    protected static Properties properties;

    @BeforeSuite
    public void setupExtentReport() {
        try {
            // Load config.properties
            properties = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);

            // Create reports folder if not exists
            Files.createDirectories(Paths.get("reports"));
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter("reports/TestReport.html");
            htmlReporter.config().setDocumentTitle("OrangeHRM Automation Report");
            htmlReporter.config().setReportName("OrangeHRM Test Report");
            htmlReporter.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Project", "OrangeHRM Automation");
            extent.setSystemInfo("Tester", "QA Automation");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @BeforeClass
    public void setupDriver() {
        String browser = properties.getProperty("browser").toLowerCase().trim();

        if (browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else {
            throw new RuntimeException("Browser not spelled correctly in config.properties");
        }

        driver.manage().window().maximize();

        try {
            Files.createDirectories(Paths.get("screenshots"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Navigate to base URL
        driver.get(properties.getProperty("url"));
    }

    @AfterMethod
    public void captureResults(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot(result.getName());
            test.fail("Test Failed: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            takeScreenshot(result.getName());
            test.pass("Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Skipped: " + result.getThrowable());
        }
    }

    public void takeScreenshot(String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String dest = "screenshots/" + testName + "_" + timestamp + ".png";
            Files.copy(src.toPath(), Paths.get(dest));
            test.addScreenCaptureFromPath(dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void tearDownExtent() {
        if (extent != null) {
            extent.flush();
        }
    }
}




