package com.rachmanperayoga.cucumber.stepdefinitions;

import com.rachmanperayoga.cucumber.pages.CartPage;
import com.rachmanperayoga.cucumber.pages.InventoryPage;
import com.rachmanperayoga.cucumber.pages.LoginPage;
import com.rachmanperayoga.cucumber.utils.DriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;

/**
 * Step Definitions for Sort Product and Add to Cart features.
 * Shared common steps (login, inventory navigation) are defined here.
 * Package: com.rachmanperayoga.cucumber
 */
public class InventorySteps {

    private static final String BASE_URL    = "https://www.saucedemo.com";
    private static final String INVENTORY_URL = "https://www.saucedemo.com/inventory.html";
    private static final String CART_URL       = "https://www.saucedemo.com/cart.html";

    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    // Stores the count of products before sort for comparison
    private int productCountBeforeSort;

    // ── Shared Given Steps ────────────────────────────────────────────────────

    @Given("saya sudah login sebagai {string} dengan password {string}")
    public void sayaSudahLoginSebagaiDenganPassword(String username, String password) {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo(BASE_URL);
        loginPage.login(username, password);
    }

    @Given("saya berada di halaman inventory")
    public void sayaBeradaDiHalamanInventory() {
        inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(
            inventoryPage.isOnInventoryPage(),
            "Expected to be on inventory page but current URL is: " + driver.getCurrentUrl()
        );
        productCountBeforeSort = inventoryPage.getProductCount();
    }

    @Given("saya belum login")
    public void sayaBelumLogin() {
        // The Background may have already logged in — quit the driver to wipe the session,
        // then spin up a fresh browser with no cookies/session storage.
        DriverManager.quitDriver();
        driver = DriverManager.getDriver();
        // Initialise page objects on the new driver
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    // ── Sort Product Steps ────────────────────────────────────────────────────

    @When("saya memilih opsi sort {string}")
    public void sayaMemilihOpsiSort(String sortOption) {
        // Map display text to sort value
        switch (sortOption) {
            case "Price (low to high)":
                inventoryPage.sortByPriceLowToHigh();
                break;
            case "Price (high to low)":
                inventoryPage.sortByPriceHighToLow();
                break;
            case "Name (A to Z)":
                inventoryPage.sortProductsBy("az");
                break;
            case "Name (Z to A)":
                inventoryPage.sortProductsBy("za");
                break;
            default:
                throw new IllegalArgumentException("Unknown sort option: " + sortOption);
        }
    }

    @Then("produk seharusnya diurutkan berdasarkan harga dari termurah ke termahal")
    public void produkSeharusnyaDiurutkanDariTermurahKeTermahal() {
        Assert.assertTrue(
            inventoryPage.arePricesSortedLowToHigh(),
            "Products are NOT sorted from lowest to highest price!"
        );
    }

    @Then("produk seharusnya diurutkan berdasarkan harga dari termahal ke termurah")
    public void produkSeharusnyaDiurutkanDariTermahalKeTermurah() {
        Assert.assertTrue(
            inventoryPage.arePricesSortedHighToLow(),
            "Products are NOT sorted from highest to lowest price!"
        );
    }

    @Then("harga produk pertama seharusnya merupakan harga terendah di halaman")
    public void hargaProdukPertamaSeharusnyaHargaTerendah() {
        double firstPrice  = inventoryPage.getFirstDisplayedPrice();
        double lowestPrice = inventoryPage.getLowestPrice();
        Assert.assertEquals(
            firstPrice, lowestPrice,
            "First product price (" + firstPrice + ") is not the lowest price (" + lowestPrice + ")"
        );
    }

    @Then("harga produk pertama seharusnya merupakan harga tertinggi di halaman")
    public void hargaProdukPertamaSeharusnyaHargaTertinggi() {
        double firstPrice   = inventoryPage.getFirstDisplayedPrice();
        double highestPrice = inventoryPage.getHighestPrice();
        Assert.assertEquals(
            firstPrice, highestPrice,
            "First product price (" + firstPrice + ") is not the highest price (" + highestPrice + ")"
        );
    }

    @Then("jumlah produk yang ditampilkan tidak boleh berubah")
    public void jumlahProdukYangDitampilkanTidakBolehBerubah() {
        int currentCount = inventoryPage.getProductCount();
        Assert.assertEquals(
            currentCount, productCountBeforeSort,
            "Product count changed after sort! Before: " + productCountBeforeSort + ", After: " + currentCount
        );
    }

    @Then("semua harga produk seharusnya terurut dari rendah ke tinggi")
    public void semuaHargaProdukSeharusnyaTerurutDariRendahKeTinggi() {
        List<Double> prices = inventoryPage.getAllProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Product price list should not be empty");
        Assert.assertTrue(
            inventoryPage.arePricesSortedLowToHigh(),
            "Prices are not sorted low to high: " + prices
        );
    }

    @Then("semua harga produk seharusnya terurut dari tinggi ke rendah")
    public void semuaHargaProdukSeharusnyaTerurutDariTinggiKeRendah() {
        List<Double> prices = inventoryPage.getAllProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Product price list should not be empty");
        Assert.assertTrue(
            inventoryPage.arePricesSortedHighToLow(),
            "Prices are not sorted high to low: " + prices
        );
    }

    @Then("produk seharusnya diurutkan berdasarkan nama dari A ke Z")
    public void produkSeharusnyaDiurutkanBerdasarkanNamaAKeZ() {
        Assert.assertTrue(
            inventoryPage.areNamesSortedAToZ(),
            "Products are NOT sorted from A to Z by name!"
        );
    }

    @Then("produk seharusnya diurutkan berdasarkan nama dari Z ke A")
    public void produkSeharusnyaDiurutkanBerdasarkanNamaZKeA() {
        Assert.assertTrue(
            inventoryPage.areNamesSortedZToA(),
            "Products are NOT sorted from Z to A by name!"
        );
    }

    // ── Add to Cart Steps ─────────────────────────────────────────────────────

    @When("saya menambahkan produk pertama ke keranjang")
    public void sayaMenambahkanProdukPertamaKeKeranjang() {
        inventoryPage.addProductToCartByIndex(0);
    }

    @When("saya menambahkan {string} produk pertama ke keranjang")
    public void sayaMenambahkanNProdukPertamaKeKeranjang(String countStr) {
        int count = Integer.parseInt(countStr);
        inventoryPage.addMultipleProductsToCart(count);
    }

    @When("saya menambahkan produk {string} ke keranjang")
    public void sayaMenambahkanProdukKeKeranjang(String productName) {
        inventoryPage.addProductToCartByName(productName);
    }

    @When("saya membuka halaman keranjang belanja")
    public void sayaMembukahalamanKeranjangBelanja() {
        inventoryPage.goToCart();
        cartPage = new CartPage(driver);
    }

    @When("saya mencoba membuka halaman inventory secara langsung")
    public void sayaMencobaMembukahalamanInventorySecaraLangsung() {
        driver.get(INVENTORY_URL);
        loginPage = new LoginPage(driver);
    }

    @When("saya mencoba membuka halaman cart secara langsung")
    public void sayaMencobaMembukahalamanCartSecaraLangsung() {
        driver.get(CART_URL);
        loginPage = new LoginPage(driver);
    }

    @When("saya menghapus produk pertama dari keranjang")
    public void sayaMenghapusProdukPertamaDariKeranjang() {
        inventoryPage.removeProductFromCartByIndex(0);
    }

    @When("saya menghapus semua produk dari keranjang")
    public void sayaMenghapusSemuaProdukDariKeranjang() {
        cartPage.removeAllItemsFromCart();
    }

    // ── Cart Assertion Steps ──────────────────────────────────────────────────

    @Then("badge keranjang seharusnya menampilkan angka {string}")
    public void badgeKeranjangSeharusnyaMenampilkanAngka(String expectedCount) {
        int actualCount = inventoryPage.getCartItemCount();
        Assert.assertEquals(
            String.valueOf(actualCount), expectedCount,
            "Cart badge should show " + expectedCount + " but shows " + actualCount
        );
    }

    @Then("jumlah item di keranjang seharusnya {string}")
    public void jumlahItemDiKeranjangSeharusnya(String expectedCount) {
        int actualCount = inventoryPage.getCartItemCount();
        Assert.assertEquals(
            actualCount, Integer.parseInt(expectedCount),
            "Expected " + expectedCount + " items in cart but found " + actualCount
        );
    }

    @Then("badge keranjang seharusnya tidak tampil")
    public void badgeKeranjangSeharusnyaTidakTampil() {
        Assert.assertFalse(
            inventoryPage.isCartBadgeDisplayed(),
            "Cart badge should NOT be displayed when cart is empty."
        );
    }

    @Then("keranjang belanja seharusnya kosong")
    public void keranjangBelanjaSeharusnyaKosong() {
        inventoryPage.goToCart();
        cartPage = new CartPage(driver);
        Assert.assertTrue(
            cartPage.isCartEmpty(),
            "Cart should be empty but contains items."
        );
    }

    @Then("produk {string} seharusnya ada di keranjang")
    public void produkSeharusnyaAdaDiKeranjang(String productName) {
        Assert.assertTrue(
            cartPage.isProductInCart(productName),
            "Product '" + productName + "' should be in cart but was not found."
        );
    }

    @Then("halaman keranjang seharusnya menampilkan {string}")
    public void halamanKeranjangSeharusnyaMenampilkan(String expectedTitle) {
        String actualTitle = cartPage.getCartTitle();
        Assert.assertEquals(
            actualTitle, expectedTitle,
            "Cart page title should be '" + expectedTitle + "' but was '" + actualTitle + "'"
        );
    }

    @Then("jumlah produk di halaman cart seharusnya {string}")
    public void jumlahProdukDiHalamanCartSeharusnya(String expectedCount) {
        int actualCount = cartPage.getCartItemCount();
        Assert.assertEquals(
            actualCount, Integer.parseInt(expectedCount),
            "Expected " + expectedCount + " products in cart page but found " + actualCount
        );
    }

    @Then("harga produk di keranjang seharusnya tidak nol")
    public void hargaProdukDiKeranjangSeharusnyaTidakNol() {
        List<Double> prices = cartPage.getCartItemPrices();
        Assert.assertFalse(prices.isEmpty(), "Cart should have at least one product with a price.");
        for (Double price : prices) {
            Assert.assertTrue(price > 0, "Product price should be greater than 0, but was: " + price);
        }
    }

    @Then("tombol produk {string} seharusnya berubah menjadi {string}")
    public void tombolProdukSeharusnyaBerubahMenjadi(String productName, String expectedButtonText) {
        String actualText = inventoryPage.getProductButtonText(productName);
        Assert.assertEquals(
            actualText, expectedButtonText,
            "Button for '" + productName + "' should be '" + expectedButtonText + "' but was '" + actualText + "'"
        );
    }

    // ── Shared Negative Steps ─────────────────────────────────────────────────

    @Then("saya seharusnya diarahkan kembali ke halaman login")
    public void sayaSeharusnyaDiarahkanKembaliKeHalamanLogin() {
        // SauceDemo redirects asynchronously — wait up to 5 s for the redirect to fire
        long deadline = System.currentTimeMillis() + 5_000;
        boolean isOnLoginPage = false;
        while (System.currentTimeMillis() < deadline) {
            String currentUrl = driver.getCurrentUrl();
            isOnLoginPage = !currentUrl.contains("inventory") &&
                            !currentUrl.contains("cart") &&
                            !currentUrl.contains("checkout");
            if (isOnLoginPage) break;
            try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        }
        String finalUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            isOnLoginPage,
            "User should be redirected to login page, but is at: " + finalUrl
        );
    }
}
