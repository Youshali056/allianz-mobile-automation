package utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import listeners.ExtentTestManager;

public class ExtentStep {

    private ExtentStep() {
        // Utility class
    }

    public static void pass(String stepName) {
        String screenshot = ScreenshotUtil.captureScreenshot(stepName);
        ExtentTestManager.getTest().pass(stepName, MediaEntityBuilder
                        .createScreenCaptureFromPath(screenshot)
                        .build()
        );
    }

    public static void fail(String stepName, Throwable error) {

        String screenshot =
                ScreenshotUtil.captureScreenshot(stepName);

        ExtentTestManager.getTest().fail(
                stepName + " - " + error.getMessage(),
                MediaEntityBuilder
                        .createScreenCaptureFromPath(screenshot)
                        .build()
        );
    }

    public static void fail(String stepName) {

        String screenshot =
                ScreenshotUtil.captureScreenshot(stepName);

        ExtentTestManager.getTest().fail(
                stepName,
                MediaEntityBuilder
                        .createScreenCaptureFromPath(screenshot)
                        .build()
        );
    }
}