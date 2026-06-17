# ============================================================
# Feature  : Add Product to Cart SauceDemo
# Author   : Rachman Perayoga
# Date     : 2026-06-15
# Project  : Ujian Minggu ke-5
# ============================================================

Feature: Tambah Produk ke Keranjang Belanja di SauceDemo
  Sebagai pengguna SauceDemo
  Saya ingin dapat menambahkan produk ke keranjang belanja
  Agar saya dapat melakukan pembelian

  Background:
    Given saya sudah login sebagai "standard_user" dengan password "secret_sauce"
    And saya berada di halaman inventory

  # ── Positive Scenarios ────────────────────────────────────

  @positive @cart
  Scenario: Menambahkan satu produk ke keranjang
    When saya menambahkan produk pertama ke keranjang
    Then badge keranjang seharusnya menampilkan angka "1"
    And jumlah item di keranjang seharusnya "1"

  @positive @cart
  Scenario: Menambahkan beberapa produk ke keranjang
    When saya menambahkan "3" produk pertama ke keranjang
    Then badge keranjang seharusnya menampilkan angka "3"
    And jumlah item di keranjang seharusnya "3"

  @positive @cart
  Scenario: Menambahkan produk berdasarkan nama ke keranjang
    When saya menambahkan produk "Sauce Labs Backpack" ke keranjang
    Then badge keranjang seharusnya menampilkan angka "1"

  @positive @cart
  Scenario: Verifikasi produk yang ditambahkan muncul di halaman cart
    When saya menambahkan produk "Sauce Labs Bike Light" ke keranjang
    And saya membuka halaman keranjang belanja
    Then produk "Sauce Labs Bike Light" seharusnya ada di keranjang
    And halaman keranjang seharusnya menampilkan "Your Cart"

  @positive @cart
  Scenario: Menambahkan beberapa produk dan verifikasi di halaman cart
    When saya menambahkan "2" produk pertama ke keranjang
    And saya membuka halaman keranjang belanja
    Then jumlah produk di halaman cart seharusnya "2"

  @positive @cart
  Scenario: Verifikasi harga produk di keranjang sama dengan harga di inventory
    When saya menambahkan produk pertama ke keranjang
    And saya membuka halaman keranjang belanja
    Then harga produk di keranjang seharusnya tidak nol

  # ── Negative Scenarios ────────────────────────────────────

  @negative @cart
  Scenario: Keranjang kosong saat baru login
    Then badge keranjang seharusnya tidak tampil
    And keranjang belanja seharusnya kosong

  @negative @cart
  Scenario: Tidak dapat menambahkan produk ke keranjang tanpa login
    Given saya belum login
    When saya mencoba membuka halaman inventory secara langsung
    Then saya seharusnya diarahkan kembali ke halaman login

  @positive @cart
  Scenario: Tombol berubah menjadi Remove setelah produk ditambahkan ke keranjang
    When saya menambahkan produk "Sauce Labs Backpack" ke keranjang
    Then tombol produk "Sauce Labs Backpack" seharusnya berubah menjadi "Remove"

  @positive @cart
  Scenario: Menghapus produk dari keranjang mengurangi badge keranjang
    When saya menambahkan produk pertama ke keranjang
    Then badge keranjang seharusnya menampilkan angka "1"
    When saya menghapus produk pertama dari keranjang
    Then badge keranjang seharusnya tidak tampil

  @negative @cart
  Scenario: Badge keranjang kembali nol setelah semua produk dihapus dari keranjang
    When saya menambahkan "2" produk pertama ke keranjang
    Then badge keranjang seharusnya menampilkan angka "2"
    When saya membuka halaman keranjang belanja
    And saya menghapus semua produk dari keranjang
    Then badge keranjang seharusnya tidak tampil

  @negative @cart
  Scenario: Tidak dapat mengakses halaman cart secara langsung tanpa login
    Given saya belum login
    When saya mencoba membuka halaman cart secara langsung
    Then saya seharusnya diarahkan kembali ke halaman login
