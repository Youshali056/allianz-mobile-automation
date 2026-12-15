package listeners;

import com.aventstack.extentreports.ExtentTest;
import drivers.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ExtentTestManagerListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test =
                ExtentManager.getExtent()
                        .createTest(result.getMethod().getMethodName());

        ExtentTestManager.setTest(test);
    }


    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest test = ExtentTestManager.getTest();

        if (test != null) {
            test.pass("Test Passed");
            takeScreenshot(result);
        }
    }


    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = ExtentTestManager.getTest();

        if (test == null) {

            test = ExtentManager.getExtent()
                    .createTest(result.getMethod().getMethodName());

            ExtentTestManager.setTest(test);
        }

        test.skip(result.getThrowable());
    }


    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = ExtentTestManager.getTest();

        if (test == null) {

            test = ExtentManager.getExtent()
                    .createTest(result.getMethod().getMethodName());

            ExtentTestManager.setTest(test);
        }

        test.fail(result.getThrowable());

        takeScreenshot(result);
    }


    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.getExtent().flush();

        ExtentTestManager.removeTest();
    }


    private void takeScreenshot(ITestResult result) {

        try {

            if (DriverManager.getDriver() == null) {
                return;
            }

            File source =
                    ((TakesScreenshot) DriverManager.getDriver())
                            .getScreenshotAs(OutputType.FILE);

            File folder = new File("screenshots");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            File destination =
                    new File(
                            folder,
                            result.getMethod().getMethodName()
                                    + "_"
                                    + System.currentTimeMillis()
                                    + ".png"
                    );

            Files.copy(
                    source.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println(
                    "Screenshot saved: "
                            + destination.getAbsolutePath()
            );

        } catch (Exception e) {

            System.out.println(
                    "Unable to capture screenshot: "
                            + e.getMessage()
            );
        }
    }
}