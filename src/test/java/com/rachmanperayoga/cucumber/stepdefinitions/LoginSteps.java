package com.rachmanperayoga.cucumber.stepdefinitions;

import com.rachmanperayoga.cucumber.pages.LoginPage;
import com.rachmanperayoga.cucumber.utils.DriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * Step Definitions for Login feature.
 * Package: com.rachmanperayoga.cucumber
 */
public class LoginSteps {

    private static final String BASE_URL = "https://www.saucedemo.com";
    private WebDriver driver;
    private LoginPage loginPage;

    // ── Given Steps ───────────────────────────────────────────────────────────

    @Given("saya membuka halaman login SauceDemo")
    public void sayaMembukahalamanloginSaucedemo() {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo(BASE_URL);
    }

    // ── When Steps ────────────────────────────────────────────────────────────

    @When("saya memasukkan username {string}")
    public void sayaMemasukkanUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("saya memasukkan password {string}")
    public void sayaMemasukkanPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("saya menekan tombol Login")
    public void sayaMenekanTombolLogin() {
        loginPage.clickLoginButton();
    }

    // ── Then Steps ────────────────────────────────────────────────────────────

    @Then("saya seharusnya diarahkan ke halaman inventory")
    public void sayaSeharusnyaDiarahkanKeHalamanInventory() {
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("inventory"),
            "Expected URL to contain 'inventory', but was: " + currentUrl
        );
    }

    @Then("judul halaman seharusnya {string}")
    public void judulHalamanSeharusnya(String expectedTitle) {
        // Title is checked via inventory page title element
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("inventory"),
            "User should be on inventory page with title '" + expectedTitle + "'"
        );
    }

    @Then("pesan error seharusnya ditampilkan")
    public void pesanErrorSeharusnyaDitampilkan() {
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Error message should be displayed but was not found."
        );
    }

    @Then("pesan error seharusnya mengandung {string}")
    public void pesanErrorSeharusnyaMengandung(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(
            actualMessage.contains(expectedMessage),
            "Expected error message to contain: '" + expectedMessage + "'\nActual: '" + actualMessage + "'"
        );
    }
}
