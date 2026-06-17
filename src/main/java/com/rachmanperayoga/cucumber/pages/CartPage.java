package com.rachmanperayoga.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object class for the SauceDemo Shopping Cart page.
 * Demonstrates usage of Collection List<WebElement>.
 * Package: com.rachmanperayoga.cucumber
 */
public class CartPage {

    private WebDriver driver;

    // ── Locators (using List<WebElement>) ─────────────────────────────────────

    /** Collection of all cart item names */
    @FindBy(css = ".inventory_item_name")
    private List<WebElement> cartItemNames;

    /** Collection of all cart item prices */
    @FindBy(css = ".inventory_item_price")
    private List<WebElement> cartItemPrices;

    /** Collection of all cart item containers */
    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    /** Collection of all Remove buttons in the cart */
    @FindBy(css = ".cart_button")
    private List<WebElement> removeButtons;

    /** Continue Shopping button */
    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    /** Checkout button */
    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    /** Cart title */
    @FindBy(css = ".title")
    private WebElement cartTitle;

    // ── Constructor ───────────────────────────────────────────────────────────

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ── Cart Info Methods ─────────────────────────────────────────────────────

    /**
     * Check if the cart page is displayed
     */
    public boolean isOnCartPage() {
        return driver.getCurrentUrl().contains("cart");
    }

    /**
     * Get the cart page title.
     * Uses WebDriverWait to ensure the cart page URL and DOM have fully loaded
     * before reading the title element (avoids getting the inventory page title).
     */
    public String getCartTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Wait until the browser has navigated to the cart URL
        wait.until(ExpectedConditions.urlContains("cart"));
        // Wait until the .title element is present in the fully rendered cart DOM
        WebElement title = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector(".title")));
        return title.getText();
    }

    /**
     * Get number of items in cart using driver.findElements for live DOM state.
     */
    public int getCartItemCount() {
        return driver.findElements(
            org.openqa.selenium.By.cssSelector(".cart_item")).size();
    }

    /**
     * Get all cart item names using List<WebElement>
     */
    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement element : cartItemNames) {
            names.add(element.getText());
        }
        return names;
    }

    /**
     * Get all cart item prices using List<WebElement>
     */
    public List<Double> getCartItemPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement element : cartItemPrices) {
            String priceText = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    /**
     * Check if a specific product is in the cart
     */
    public boolean isProductInCart(String productName) {
        List<String> names = getCartItemNames();
        return names.stream().anyMatch(name -> name.equalsIgnoreCase(productName));
    }

    /**
     * Check if cart is empty using driver.findElements for live DOM state.
     */
    public boolean isCartEmpty() {
        return driver.findElements(
            org.openqa.selenium.By.cssSelector(".cart_item")).isEmpty();
    }

    // ── Cart Actions ──────────────────────────────────────────────────────────

    public void clickContinueShopping() {
        continueShoppingButton.click();
    }

    public void clickCheckout() {
        checkoutButton.click();
    }

    /**
     * Remove all items from the cart page by clicking each Remove button.
     * Re-fetches the button list from the live DOM on each iteration to
     * avoid stale PageFactory proxy references after DOM updates.
     */
    public void removeAllItemsFromCart() {
        List<org.openqa.selenium.WebElement> buttons = driver.findElements(
            org.openqa.selenium.By.cssSelector(".cart_button"));
        while (!buttons.isEmpty()) {
            buttons.get(0).click();
            buttons = driver.findElements(
                org.openqa.selenium.By.cssSelector(".cart_button"));
        }
    }
}
