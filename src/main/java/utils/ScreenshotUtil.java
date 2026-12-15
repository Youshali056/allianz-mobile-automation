package utils;

import drivers.DriverManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {

    public static String captureScreenshot(String stepName) {

        try {
            String folder = "screenshots";
            Files.createDirectories(Path.of(folder));

            String fileName = stepName.replaceAll("[^a-zA-Z0-9-_]", "_")
                    + "_" + System.currentTimeMillis()
                    + ".png";

            Path destination = Path.of(folder, fileName);

            File source = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(
                    source.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return destination.toAbsolutePath().toString();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to capture screenshot: " + stepName,
                    e
            );
        }
    }
}