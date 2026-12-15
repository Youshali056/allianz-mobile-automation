package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static final ExtentReports extent = createReport();

    private static ExtentReports createReport() {

        ExtentSparkReporter reporter =
                new ExtentSparkReporter(
                        "reports/ExtentReport.html");

        ExtentReports report = new ExtentReports();
        report.attachReporter(reporter);

        report.setSystemInfo("Project", "MobileProject");
        report.setSystemInfo("Environment", "SAT-Proj");

        return report;
    }

    public static ExtentReports getExtent() {
        return extent;
    }
}