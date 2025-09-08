package utils;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    /**
     * Capture screenshot for a test step and attach to ExtentTest
     *
     * @param driver   WebDriver instance
     * @param test     ExtentTest instance
     * @param testName Name of the test case or step
     */
    public static void captureScreenshot(WebDriver driver, ExtentTest test, String testName) {
        try {
            // Create screenshots folder if not exists
            Files.createDirectories(Paths.get("screenshots"));

            // Capture screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String dest = "screenshots/" + testName + "_" + timestamp + ".png";
            Files.copy(src.toPath(), Paths.get(dest));

            // Attach screenshot to Extent report
            if (test != null) {
                test.addScreenCaptureFromPath(dest);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
