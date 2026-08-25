package com.ecommerce.listeners;

import com.ecommerce.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotListener implements ITestListener {
    private static final DateTimeFormatter TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (!(driver instanceof TakesScreenshot screenshotDriver)) {
                return;
            }

            Path outputDirectory = Path.of("reports", "screenshots");
            Files.createDirectories(outputDirectory);
            Path destination = outputDirectory.resolve(
                    safeName(result.getMethod().getMethodName())
                            + "-" + LocalDateTime.now().format(TIMESTAMP) + ".png"
            );

            Files.copy(
                    screenshotDriver.getScreenshotAs(OutputType.FILE).toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );
            result.setAttribute("failureScreenshot", destination.toAbsolutePath().toString());
        } catch (IOException | RuntimeException exception) {
            result.setAttribute("screenshotError", exception.getMessage());
        }
    }

    private String safeName(String value) {
        return value.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
