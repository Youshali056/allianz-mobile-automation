package utils;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportBackupUtil {

    public static void backupPreviousResults() {

        Path reportsFolder = Paths.get("reports");
        Path screenshotsFolder = Paths.get("screenshots");

        try {

            // If there is nothing to backup, simply return
            if (!Files.exists(reportsFolder) &&
                    !Files.exists(screenshotsFolder)) {
                return;
            }

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

            Path archiveFolder = Paths.get("archive", timestamp);

            Files.createDirectories(archiveFolder);

            // Backup report
            if (Files.exists(reportsFolder)) {

                Path report = reportsFolder.resolve("ExtentReport.html");

                if (Files.exists(report)) {
                    Files.copy(
                            report,
                            archiveFolder.resolve("ExtentReport.html"),
                            StandardCopyOption.REPLACE_EXISTING
                    );
                }
            }

            // Backup screenshots
            if (Files.exists(screenshotsFolder)) {

                Path backupScreenshots =
                        archiveFolder.resolve("screenshots");

                Files.createDirectories(backupScreenshots);

                try (DirectoryStream<Path> stream =
                             Files.newDirectoryStream(screenshotsFolder, "*.png")) {

                    for (Path screenshot : stream) {

                        Files.copy(
                                screenshot,
                                backupScreenshots.resolve(screenshot.getFileName()),
                                StandardCopyOption.REPLACE_EXISTING
                        );
                    }
                }
            }

            // Delete current report
            if (Files.exists(reportsFolder)) {
                Path report = reportsFolder.resolve("ExtentReport.html");

                if (Files.exists(report)) {
                    Files.delete(report);
                }
            }

            // Delete current screenshots
            if (Files.exists(screenshotsFolder)) {

                try (DirectoryStream<Path> stream =
                             Files.newDirectoryStream(screenshotsFolder, "*.png")) {

                    for (Path screenshot : stream) {
                        Files.delete(screenshot);
                    }
                }
            }


        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to backup previous reports and screenshots",
                    e
            );
        }
    }
}