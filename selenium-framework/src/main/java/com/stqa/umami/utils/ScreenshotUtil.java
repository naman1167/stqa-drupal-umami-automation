package com.stqa.umami.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Captures browser screenshots to reports/screenshots/.
 */
public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }
        new File("reports/screenshots").mkdirs();
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = "reports/screenshots/" + testName + "_" + timestamp + ".png";
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(src, new File(filePath));
            return filePath;
        } catch (IOException e) {
            return null;
        }
    }
}
