package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;

public class ReportManager {
    private static ExtentReports extent;

    public static ExtentReports getExtent() {
        if (extent == null) {
            try { Files.createDirectories(Path.of("reports")); } catch (Exception ignored) {}
            ExtentSparkReporter reporter = new ExtentSparkReporter("reports/extent-report.html");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
