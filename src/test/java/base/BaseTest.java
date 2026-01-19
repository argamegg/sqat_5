package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import utils.DriverFactory;
import utils.LoggerUtil;
import utils.ReportManager;
import utils.ScreenshotUtil;

public class BaseTest {
    protected WebDriver driver;
    protected Logger log;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        extent = ReportManager.getExtent();
    }

    @BeforeMethod
    public void setup(java.lang.reflect.Method method) {
        log = LoggerUtil.getLogger(this.getClass());
        driver = DriverFactory.createChrome();

        test = extent.createTest(method.getName());
        log.info("START TEST: {}", method.getName());
        test.info("Test started");
    }

    @AfterMethod
    public void teardown(ITestResult result) {
        String name = result.getMethod().getMethodName();

        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("FAILED: {} | Reason: {}", name, result.getThrowable());
            test.fail(result.getThrowable());

            String path = ScreenshotUtil.takeScreenshot(driver, name);
            if (path != null) {
                String relative = "../" + path;
                test.addScreenCaptureFromPath(relative);
                test.info("Screenshot saved: " + relative);
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("PASSED: {}", name);
            test.pass("Passed");
        } else {
            log.warn("SKIPPED: {}", name);
            test.skip("Skipped");
        }

        if (driver != null) driver.quit();
        log.info("END TEST: {}", name);
    }

    @AfterSuite
    public void afterSuite() {
        if (extent != null) extent.flush();
    }
}
