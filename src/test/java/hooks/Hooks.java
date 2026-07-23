package hooks;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utilities.ReportManager;
import utilities.ScreenshotUtil;

public class Hooks {

    @Before
    public void setup(Scenario scenario) throws Exception {
        BaseClass.initDriver();
        ReportManager.initReport();
        ReportManager.createTest(scenario.getName());
        ReportManager.getTest().info("Starting scenario: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) throws Exception {
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshotUtil.captureScreenshot("failure");
            final byte[] screenshot = ((TakesScreenshot) BaseClass.driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "error_screenshot");
            ReportManager.getTest().fail("Scenario failed")
                    .addScreenCaptureFromPath(screenshotPath);
        }
        else {
            ReportManager.getTest().pass("Scenario passed");
        }
        ReportManager.flushReport();
        BaseClass.quitDriver();
    }
}
