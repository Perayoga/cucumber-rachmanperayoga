# ============================================================
# Feature  : Sort Harga Produk SauceDemo
# Author   : Rachman Perayoga
# Date     : 2026-06-15
# Project  : Ujian Minggu ke-5
# ============================================================

Feature: Sort Harga Produk di SauceDemo
  Sebagai pengguna SauceDemo
  Saya ingin dapat mengurutkan produk berdasarkan harga
  Agar saya dapat menemukan produk termurah atau termahal dengan mudah

  Background:
    Given saya sudah login sebagai "standard_user" dengan password "secret_sauce"
    And saya berada di halaman inventory

  # ── Positive Scenarios ────────────────────────────────────

  @positive @sort
  Scenario: Sort harga produk dari Termurah ke Termahal (Low to High)
    When saya memilih opsi sort "Price (low to high)"
    Then produk seharusnya diurutkan berdasarkan harga dari termurah ke termahal
    And harga produk pertama seharusnya merupakan harga terendah di halaman

  @positive @sort
  Scenario: Sort harga produk dari Termahal ke Termurah (High to Low)
    When saya memilih opsi sort "Price (high to low)"
    Then produk seharusnya diurutkan berdasarkan harga dari termahal ke termurah
    And harga produk pertama seharusnya merupakan harga tertinggi di halaman

  @positive @sort
  Scenario: Verifikasi semua produk masih tampil setelah sort Low to High
    When saya memilih opsi sort "Price (low to high)"
    Then jumlah produk yang ditampilkan tidak boleh berubah
    And semua harga produk seharusnya terurut dari rendah ke tinggi

  @positive @sort
  Scenario: Verifikasi semua produk masih tampil setelah sort High to Low
    When saya memilih opsi sort "Price (high to low)"
    Then jumlah produk yang ditampilkan tidak boleh berubah
    And semua harga produk seharusnya terurut dari tinggi ke rendah

  @positive @sort
  Scenario: Sort produk berdasarkan nama dari A ke Z
    When saya memilih opsi sort "Name (A to Z)"
    Then produk seharusnya diurutkan berdasarkan nama dari A ke Z
    And jumlah produk yang ditampilkan tidak boleh berubah

  @positive @sort
  Scenario: Sort produk berdasarkan nama dari Z ke A
    When saya memilih opsi sort "Name (Z to A)"
    Then produk seharusnya diurutkan berdasarkan nama dari Z ke A
    And jumlah produk yang ditampilkan tidak boleh berubah

  @positive @sort
  Scenario: Verifikasi sort Low to High dan kemudian High to Low menampilkan urutan terbalik
    When saya memilih opsi sort "Price (low to high)"
    Then produk seharusnya diurutkan berdasarkan harga dari termurah ke termahal
    When saya memilih opsi sort "Price (high to low)"
    Then produk seharusnya diurutkan berdasarkan harga dari termahal ke termurah

  # ── Negative Scenarios ────────────────────────────────────

  @negative @sort
  Scenario: Halaman inventory tidak dapat diakses tanpa login
    Given saya belum login
    When saya mencoba membuka halaman inventory secara langsung
    Then saya seharusnya diarahkan kembali ke halaman login
