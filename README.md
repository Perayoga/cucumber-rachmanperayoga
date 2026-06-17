# cucumber-rachmanperayoga
# spreadsheet: https://docs.google.com/spreadsheets/d/1phEuf5ciOusTTJ7uTodoY1wYFPjx_rC77T6VJGjts3M/edit?usp=sharing 

> **Proyek Ujian Minggu ke-5** — Automation Testing Web SauceDemo menggunakan Cucumber + Selenium + TestNG

---

## 📋 Deskripsi Proyek

Proyek ini merupakan implementasi **Automation Testing** untuk website [SauceDemo](https://www.saucedemo.com) menggunakan:

- **Cucumber** (BDD Framework)
- **Selenium WebDriver** (Browser Automation)
- **TestNG** (Test Runner)
- **WebDriverManager** (Automatic ChromeDriver Management)
- **Page Object Model (POM)** pattern
- **`List<WebElement>`** untuk koleksi elemen web

### Fitur yang Diuji

| No | Fitur | Skenario Positif | Skenario Negatif |
|----|-------|-----------------|-----------------|
| 1  | **Login** | Login dengan kredensial valid (standard_user, problem_user, performance_glitch_user) | Login dengan username salah, password salah, field kosong, akun terkunci |
| 2  | **Sort Harga Produk** | Sort harga Termurah→Termahal (Low to High), Sort harga Termahal→Termurah (High to Low), Verifikasi jumlah produk tidak berubah | Akses halaman inventory tanpa login |
| 3  | **Add Product to Cart** | Tambah 1 produk, tambah beberapa produk, tambah by nama, verifikasi di halaman cart | Keranjang kosong saat baru login, akses tanpa login |

---

## 📁 Struktur Proyek

```
cucumber-rachmanperayoga/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/rachmanperayoga/cucumber/
│   │           ├── pages/
│   │           │   ├── LoginPage.java          # Page Object untuk halaman Login
│   │           │   ├── InventoryPage.java      # Page Object untuk halaman Produk (dengan List<WebElement>)
│   │           │   └── CartPage.java           # Page Object untuk halaman Cart (dengan List<WebElement>)
│   │           └── utils/
│   │               └── DriverManager.java      # Singleton WebDriver manager
│   └── test/
│       ├── java/
│       │   └── com/rachmanperayoga/cucumber/
│       │       ├── runner/
│       │       │   └── TestRunner.java         # Cucumber TestNG Runner
│       │       └── stepdefinitions/
│       │           ├── LoginSteps.java         # Step Definitions untuk Login
│       │           ├── InventorySteps.java     # Step Definitions untuk Sort & Cart
│       │           └── Hooks.java              # Before/After hooks + screenshot on failure
│       └── resources/
│           ├── features/
│           │   ├── login.feature               # Feature: Login
│           │   ├── sort_product.feature        # Feature: Sort Harga Produk
│           │   └── add_to_cart.feature         # Feature: Add to Cart
│           └── testng.xml                      # TestNG Suite configuration
└── pom.xml
```

---

## 🚀 Cara Menjalankan

### Prasyarat

- Java 17+
- Maven 3.6+
- Google Chrome (terbaru)
- Koneksi internet (WebDriverManager otomatis mendownload ChromeDriver)

### Jalankan Semua Test

```bash
mvn test
```

### Jalankan Berdasarkan Tag

```bash
# Hanya test Login
mvn test -Dcucumber.filter.tags="@login"

# Hanya test Sort Produk
mvn test -Dcucumber.filter.tags="@sort"

# Hanya test Add to Cart
mvn test -Dcucumber.filter.tags="@cart"

# Hanya skenario positif
mvn test -Dcucumber.filter.tags="@positive"

# Hanya skenario negatif
mvn test -Dcucumber.filter.tags="@negative"
```

### Compile saja

```bash
mvn compile test-compile
```

---

## 📊 Laporan Test

Setelah menjalankan test, laporan tersedia di:

| Format | Lokasi |
|--------|--------|
| **HTML** | `target/cucumber-reports/cucumber-report.html` |
| **JSON** | `target/cucumber-reports/cucumber-report.json` |
| **JUnit XML** | `target/cucumber-reports/cucumber-report.xml` |

---

## 🔑 Kredensial SauceDemo

| Username | Password | Keterangan |
|----------|----------|------------|
| `standard_user` | `secret_sauce` | User standar (digunakan utama) |
| `locked_out_user` | `secret_sauce` | User yang dikunci (skenario negatif) |
| `problem_user` | `secret_sauce` | User dengan masalah |
| `performance_glitch_user` | `secret_sauce` | User dengan performa lambat |

---

## 📝 Implementasi `List<WebElement>`

Penggunaan `Collection List<WebElement>` diimplementasikan di:

### `InventoryPage.java`
```java
// Koleksi semua nama produk
@FindBy(css = ".inventory_item_name")
private List<WebElement> productNameElements;

// Koleksi semua harga produk
@FindBy(css = ".inventory_item_price")
private List<WebElement> productPriceElements;

// Koleksi semua tombol "Add to cart"
@FindBy(css = ".btn_inventory")
private List<WebElement> addToCartButtons;
```

### `CartPage.java`
```java
// Koleksi semua item di keranjang
@FindBy(css = ".cart_item")
private List<WebElement> cartItems;

// Koleksi semua nama item di keranjang
@FindBy(css = ".inventory_item_name")
private List<WebElement> cartItemNames;
```

---

## 📄 Dokumentasi SIT (System Integration Test)

🔗 **Google Spreadsheet SIT:**
[Klik di sini untuk melihat dokumentasi SIT](https://docs.google.com/spreadsheets/d/LINK_SPREADSHEET_SIT_ANDA_DI_SINI)

> **Catatan:** Ganti `LINK_SPREADSHEET_SIT_ANDA_DI_SINI` dengan ID spreadsheet Google Sheets SIT Anda yang sebenarnya.

---

## 👤 Author

**Rachman Perayoga**
- Package: `com.rachmanperayoga.cucumber`
- Project: `cucumber-rachmanperayoga`

---

## 📚 Teknologi yang Digunakan

| Library | Versi | Kegunaan |
|---------|-------|----------|
| Selenium Java | 4.18.1 | Browser automation |
| Cucumber Java | 7.14.0 | BDD framework |
| Cucumber TestNG | 7.14.0 | TestNG integration |
| TestNG | 7.10.2 | Test runner |
| WebDriverManager | 5.8.0 | Auto ChromeDriver management |
| ExtentReports | 2.40.2 | Test reporting |
| Commons IO | 2.11.0 | IO utilities |
