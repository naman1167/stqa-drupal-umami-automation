package com.stqa.umami.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

/**
 * Provides a singleton ExtentReports instance configured with ExtentSparkReporter.
 */
public class ExtentManager {
    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            new File("reports").mkdirs();
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("STQA - Drupal Umami Automation Report");
            spark.config().setReportName("Drupal Umami Demo - Selenium TestNG Results");
            spark.config().setCss(
                "@keyframes fadeSlideUp { from { opacity: 0; transform: translateY(10px); } to { opacity: 1; transform: translateY(0); } } " +
                ".test-item, .card, .detail-body .row { animation: fadeSlideUp 0.45s cubic-bezier(0.22, 1, 0.36, 1) both; } " +
                ".test-item { transition: transform 0.2s ease, background-color 0.2s ease, border-left 0.2s ease; border-radius: 8px; margin: 4px 6px; } " +
                ".test-item:hover { transform: translateX(4px); background-color: rgba(99, 102, 241, 0.12) !important; } " +
                ".r-img { border-radius: 10px; border: 1px solid rgba(255,255,255,0.12); transition: transform 0.25s cubic-bezier(0.22, 1, 0.36, 1), box-shadow 0.25s ease; } " +
                ".r-img:hover { transform: scale(1.04); box-shadow: 0 12px 28px rgba(0,0,0,0.45); } " +
                ".badge { border-radius: 999px; padding: 4px 10px; font-weight: 600; letter-spacing: 0.3px; } " +
                ".header { backdrop-filter: blur(10px); border-bottom: 1px solid rgba(255,255,255,0.08); }"
            );
            spark.config().setJs(
                "document.addEventListener('click', function(e) { " +
                "  if (e.target.closest('.test-item')) { " +
                "    var detail = document.querySelector('.test-content'); " +
                "    if (detail) { detail.style.animation = 'none'; detail.offsetHeight; detail.style.animation = 'fadeSlideUp 0.35s cubic-bezier(0.22, 1, 0.36, 1)'; } " +
                "  } " +
                "});"
            );

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "STQA - Problem Statement #19");
            extent.setSystemInfo("Application", "Drupal 11 Umami Demo");
            extent.setSystemInfo("Base URL", ConfigReader.get("baseUrl"));
            extent.setSystemInfo("Framework", "Selenium WebDriver 4 + TestNG + POM");
            extent.setSystemInfo("Browser", ConfigReader.get("browser") + " (Headless)");
            extent.setSystemInfo("Environment", "Local DDEV + Docker (Colima)");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
        return extent;
    }
}
