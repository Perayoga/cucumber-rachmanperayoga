package com.rachmanperayoga.cucumber.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Utility class to manage WebDriver lifecycle.
 * Package: com.rachmanperayoga.cucumber
 */
public class DriverManager {

    private static WebDriver driver;

    private DriverManager() {
        // Utility class — prevent instantiation
    }

    /**
     * Initialize and return a ChromeDriver instance.
     * Uses WebDriverManager to automatically manage the ChromeDriver binary.
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--remote-allow-origins=*");

            driver = new ChromeDriver(options);
            // Do NOT set implicit wait — mixing implicit + explicit (WebDriverWait) waits
            // causes non-deterministic behaviour in Selenium 4.18+.
            // All waiting is handled by explicit WebDriverWait in page objects.
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        }
        return driver;
    }

    /**
     * Quit the WebDriver and clean up the instance.
     * Uses try-finally so driver is always set to null even if quit() throws,
     * preventing stale driver reuse across scenarios.
     */
    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Warning: error while quitting driver: " + e.getMessage());
            } finally {
                driver = null;
            }
        }
    }
}
