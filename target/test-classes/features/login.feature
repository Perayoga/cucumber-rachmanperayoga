# ============================================================
# Feature  : Login SauceDemo
# Author   : Rachman Perayoga
# Date     : 2026-06-15
# Project  : Ujian Minggu ke-5
# ============================================================

Feature: Login ke SauceDemo
  Sebagai pengguna SauceDemo
  Saya ingin dapat melakukan login ke aplikasi
  Agar saya dapat mengakses halaman produk

  Background:
    Given saya membuka halaman login SauceDemo

  # ── Positive Scenarios ────────────────────────────────────

  @positive @login
  Scenario: Login berhasil dengan kredensial valid
    When saya memasukkan username "standard_user"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then saya seharusnya diarahkan ke halaman inventory
    And judul halaman seharusnya "Products"

  @positive @login
  Scenario: Login berhasil dengan akun problem_user
    When saya memasukkan username "problem_user"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then saya seharusnya diarahkan ke halaman inventory

  @positive @login
  Scenario: Login berhasil dengan akun performance_glitch_user
    When saya memasukkan username "performance_glitch_user"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then saya seharusnya diarahkan ke halaman inventory

  # ── Negative Scenarios ────────────────────────────────────

  @negative @login
  Scenario: Login gagal dengan username yang salah
    When saya memasukkan username "wrong_user"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username and password do not match any user in this service"

  @negative @login
  Scenario: Login gagal dengan password yang salah
    When saya memasukkan username "standard_user"
    And saya memasukkan password "wrong_password"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username and password do not match any user in this service"

  @negative @login
  Scenario: Login gagal dengan username dan password kosong
    When saya memasukkan username ""
    And saya memasukkan password ""
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username is required"

  @negative @login
  Scenario: Login gagal dengan username kosong
    When saya memasukkan username ""
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username is required"

  @negative @login
  Scenario: Login gagal dengan password kosong
    When saya memasukkan username "standard_user"
    And saya memasukkan password ""
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Password is required"

  @negative @login
  Scenario: Login gagal dengan akun yang dikunci
    When saya memasukkan username "locked_out_user"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Sorry, this user has been locked out"

  @negative @login
  Scenario: Login gagal dengan injeksi SQL pada username
    When saya memasukkan username "' OR '1'='1"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username and password do not match any user in this service"

  @negative @login
  Scenario: Login gagal dengan injeksi XSS pada username
    When saya memasukkan username "<script>alert('xss')</script>"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username and password do not match any user in this service"

  @negative @login
  Scenario: Login gagal dengan username mengandung karakter spesial
    When saya memasukkan username "user@!#$%^"
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username and password do not match any user in this service"

  @negative @login
  Scenario: Login gagal dengan username mengandung spasi di depan dan belakang
    When saya memasukkan username " standard_user "
    And saya memasukkan password "secret_sauce"
    And saya menekan tombol Login
    Then pesan error seharusnya ditampilkan
    And pesan error seharusnya mengandung "Epic sadface: Username and password do not match any user in this service"
