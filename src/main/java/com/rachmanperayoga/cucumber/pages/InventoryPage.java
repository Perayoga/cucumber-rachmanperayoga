package com.rachmanperayoga.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object class for the SauceDemo Inventory (Products) page.
 * Demonstrates usage of Collection List<WebElement>.
 * Package: com.rachmanperayoga.cucumber
 */
public class InventoryPage {

    private WebDriver driver;

    // ── Locators (using List<WebElement> as required) ─────────────────────────

    /** Collection of all product name elements on the inventory page */
    @FindBy(css = ".inventory_item_name")
    private List<WebElement> productNameElements;

    /** Collection of all product price elements on the inventory page */
    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPriceElements;

    /** Collection of all "Add to cart" buttons on the inventory page.
     *  Uses data-test^='add-to-cart' to EXCLUDE "Remove" buttons which have data-test^='remove'. */
    @FindBy(css = "[data-test^='add-to-cart']")
    private List<WebElement> addToCartButtons;

    /** Collection of all "Remove" buttons (items already in cart) */
    @FindBy(css = "[data-test^='remove']")
    private List<WebElement> removeFromCartButtons;

    /** Collection of all inventory item containers */
    @FindBy(css = ".inventory_item")
    private List<WebElement> inventoryItems;

    /** Sort dropdown */
    @FindBy(css = ".product_sort_container")
    private WebElement sortDropdown;

    /** Shopping cart badge showing item count */
    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    /** Shopping cart link */
    @FindBy(css = ".shopping_cart_link")
    private WebElement cartLink;

    /** Page title on inventory page */
    @FindBy(css = ".title")
    private WebElement pageTitle;

    // ── Constructor ───────────────────────────────────────────────────────────

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ── Navigation ────────────────────────────────────────────────────────────

    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    // ── Sort Actions ──────────────────────────────────────────────────────────

    /**
     * Sort products by a given option value.
     * Options: "az", "za", "lohi" (low to high price), "hilo" (high to low price)
     */
    public void sortProductsBy(String sortOption) {
        Select select = new Select(sortDropdown);
        select.selectByValue(sortOption);
    }

    public void sortByPriceLowToHigh() {
        sortProductsBy("lohi");
    }

    public void sortByPriceHighToLow() {
        sortProductsBy("hilo");
    }

    // ── Product List Methods (using List<WebElement>) ─────────────────────────

    /**
     * Get all product names from the page using List<WebElement>
     */
    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement element : productNameElements) {
            names.add(element.getText());
        }
        return names;
    }

    /**
     * Get all product prices from the page using List<WebElement>
     */
    public List<Double> getAllProductPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement element : productPriceElements) {
            String priceText = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    /**
     * Get the count of products displayed
     */
    public int getProductCount() {
        return inventoryItems.size();
    }

    /**
     * Check if prices are sorted in ascending order (low to high)
     */
    public boolean arePricesSortedLowToHigh() {
        List<Double> prices = getAllProductPrices();
        List<Double> sortedPrices = new ArrayList<>(prices);
        Collections.sort(sortedPrices);
        return prices.equals(sortedPrices);
    }

    /**
     * Check if prices are sorted in descending order (high to low)
     */
    public boolean arePricesSortedHighToLow() {
        List<Double> prices = getAllProductPrices();
        List<Double> sortedPrices = new ArrayList<>(prices);
        sortedPrices.sort(Collections.reverseOrder());
        return prices.equals(sortedPrices);
    }

    /**
     * Get the lowest product price from the list
     */
    public double getLowestPrice() {
        return Collections.min(getAllProductPrices());
    }

    /**
     * Get the highest product price from the list
     */
    public double getHighestPrice() {
        return Collections.max(getAllProductPrices());
    }

    /**
     * Check if names are sorted in ascending order (A to Z)
     */
    public boolean areNamesSortedAToZ() {
        List<String> names = getAllProductNames();
        List<String> sortedNames = names.stream()
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .collect(Collectors.toList());
        return names.equals(sortedNames);
    }

    /**
     * Check if names are sorted in descending order (Z to A)
     */
    public boolean areNamesSortedZToA() {
        List<String> names = getAllProductNames();
        List<String> sortedNames = names.stream()
            .sorted(String.CASE_INSENSITIVE_ORDER.reversed())
            .collect(Collectors.toList());
        return names.equals(sortedNames);
    }

    /**
     * Get the first displayed price (after sorting)
     */
    public double getFirstDisplayedPrice() {
        String priceText = productPriceElements.get(0).getText().replace("$", "").trim();
        return Double.parseDouble(priceText);
    }

    // ── Cart Actions ──────────────────────────────────────────────────────────

    /**
     * Add a product to cart by its index (0-based) using List<WebElement>.
     * Re-fetches fresh elements each time to avoid stale PageFactory proxy issues.
     */
    public void addProductToCartByIndex(int index) {
        // Use driver.findElements for a live DOM lookup each time
        List<WebElement> buttons = driver.findElements(
            org.openqa.selenium.By.cssSelector("[data-test^='add-to-cart']"));
        if (index >= 0 && index < buttons.size()) {
            buttons.get(index).click();
        } else {
            throw new IndexOutOfBoundsException(
                "Product index " + index + " is out of range. Available add-to-cart buttons: " + buttons.size()
            );
        }
    }

    /**
     * Add a product to cart by product name.
     * Builds the data-test attribute value from the product name to target the exact button.
     */
    public void addProductToCartByName(String productName) {
        // Construct the data-test attribute: e.g. "Sauce Labs Backpack" -> "add-to-cart-sauce-labs-backpack"
        String dataTestValue = "add-to-cart-" + productName.toLowerCase()
                .replace(" ", "-")
                .replaceAll("[^a-z0-9-]", "");
        try {
            org.openqa.selenium.WebElement button = driver.findElement(
                org.openqa.selenium.By.cssSelector("[data-test='" + dataTestValue + "']"));
            button.click();
        } catch (org.openqa.selenium.NoSuchElementException e) {
            throw new RuntimeException(
                "Add-to-cart button not found for product: '" + productName +
                "' (tried data-test='" + dataTestValue + "')");
        }
    }

    /**
     * Add multiple products to cart (first N products) using List<WebElement>.
     * Waits for each clicked button to become stale before proceeding, ensuring
     * the React DOM has settled before re-querying the next add-to-cart button.
     * This avoids the race condition where a fast second findElements call still
     * sees the previous button before React re-renders it to 'Remove'.
     */
    public void addMultipleProductsToCart(int count) {
        for (int i = 0; i < count; i++) {
            List<WebElement> currentButtons = driver.findElements(
                By.cssSelector("[data-test^='add-to-cart']"));
            if (currentButtons.isEmpty()) {
                System.out.println("Warning: no more add-to-cart buttons available after " + i + " adds.");
                break;
            }
            WebElement btn = currentButtons.get(0);
            btn.click();
            // Wait for this button to become stale (React replaced it with 'Remove')
            // This guarantees the DOM has settled before the next iteration re-queries.
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.stalenessOf(btn));
            } catch (Exception e) {
                System.out.println("Warning: button did not go stale after add " + i + ": " + e.getMessage());
            }
        }
    }

    /**
     * Get the cart item count displayed in the badge.
     * Uses WebDriverWait (Selenium 4.18+: findElements does NOT poll with implicit wait).
     * Waits up to 5 seconds for the badge to appear after a cart action.
     * Returns 0 if no badge is found within that window.
     */
    public int getCartItemCount() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement badge = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".shopping_cart_badge")));
            return Integer.parseInt(badge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Check if cart badge is displayed (i.e., at least 1 item in cart).
     * Uses a short WebDriverWait (2 s) so removal/reset is reflected quickly.
     */
    public boolean isCartBadgeDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            WebElement badge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".shopping_cart_badge")));
            return badge.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Navigate to the shopping cart
     */
    public void goToCart() {
        cartLink.click();
    }

    /**
     * Remove a product from cart by its index (0-based) on the inventory page.
     * Uses WebDriverWait to ensure the Remove button is present before clicking
     * (with implicit wait removed, findElements is instant — so we must wait
     * explicitly for the React-rendered Remove button to appear).
     */
    public void removeProductFromCartByIndex(int index) {
        By removeSelector = By.cssSelector("[data-test^='remove']");
        // Wait until at least one Remove button is present in the DOM
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.numberOfElementsToBeMoreThan(removeSelector, 0));
        } catch (Exception e) {
            System.out.println("Warning: no remove buttons appeared: " + e.getMessage());
        }
        List<WebElement> buttons = driver.findElements(removeSelector);
        if (index >= 0 && index < buttons.size()) {
            buttons.get(index).click();
        } else {
            throw new IndexOutOfBoundsException(
                "Remove button index " + index + " is out of range. Available remove buttons: " + buttons.size()
            );
        }
    }

    /**
     * Get the text of the cart button (Add to cart / Remove) for a given product name.
     */
    public String getProductButtonText(String productName) {
        // Try to find the add-to-cart button first
        String addDataTest = "add-to-cart-" + productName.toLowerCase()
                .replace(" ", "-")
                .replaceAll("[^a-z0-9-]", "");
        String removeDataTest = "remove-" + productName.toLowerCase()
                .replace(" ", "-")
                .replaceAll("[^a-z0-9-]", "");
        try {
            WebElement addBtn = driver.findElement(
                org.openqa.selenium.By.cssSelector("[data-test='" + addDataTest + "']"));
            return addBtn.getText();
        } catch (org.openqa.selenium.NoSuchElementException e1) {
            try {
                WebElement removeBtn = driver.findElement(
                    org.openqa.selenium.By.cssSelector("[data-test='" + removeDataTest + "']"));
                return removeBtn.getText();
            } catch (org.openqa.selenium.NoSuchElementException e2) {
                throw new RuntimeException(
                    "No cart button found for product: '" + productName + "'");
            }
        }
    }
}
