package com.rachmanperayoga.cucumber.stepdefinitions;

import com.rachmanperayoga.cucumber.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Cucumber Hooks for setup and teardown lifecycle management.
 * Package: com.rachmanperayoga.cucumber
 */
public class Hooks {

    /**
     * Runs before each scenario — ensures WebDriver is initialized.
     */
    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        System.out.println("============================================================");
        System.out.println("▶  Starting Scenario: " + scenario.getName());
        System.out.println("   Tags: " + scenario.getSourceTagNames());
        System.out.println("============================================================");
        // Initialize driver (if not already initialized)
        DriverManager.getDriver();
    }

    /**
     * Runs after each scenario — takes screenshot on failure, then quits driver.
     */
    @After(order = 0)
    public void afterScenario(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        // Take screenshot on failure and attach to report
        if (scenario.isFailed()) {
            System.out.println("✗  Scenario FAILED: " + scenario.getName());
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot on Failure - " + scenario.getName());
            } catch (Exception e) {
                System.err.println("Failed to take screenshot: " + e.getMessage());
            }
        } else {
            System.out.println("✓  Scenario PASSED: " + scenario.getName());
        }

        System.out.println("============================================================\n");

        // Quit driver after each scenario to ensure clean state
        DriverManager.quitDriver();
    }
}
