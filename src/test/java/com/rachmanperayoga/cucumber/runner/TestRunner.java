package com.rachmanperayoga.cucumber.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG Cucumber Test Runner.
 * Runs all feature files in the features directory using TestNG.
 * Package: com.rachmanperayoga.cucumber
 */
@CucumberOptions(
    features  = "src/test/resources/features",
    glue      = "com.rachmanperayoga.cucumber.stepdefinitions",
    tags      = "not @wip",
    plugin    = {
        "pretty",
        "html:target/cucumber-reports/cucumber-report.html",
        "json:target/cucumber-reports/cucumber-report.json",
        "junit:target/cucumber-reports/cucumber-report.xml"
    },
    monochrome = true,
    dryRun     = false
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // TestNG will automatically discover and run all scenarios
    // via AbstractTestNGCucumberTests
}
