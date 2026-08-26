package br.com.qa.tests;

import com.microsoft.playwright.options.AriaRole;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PurchaseTest extends SandboxTest {

    @Test
    @DisplayName("Deve realizar compra com sucesso")
    void shouldCompletePurchaseSuccessfully() {
        String baseUrl = System.getProperty("baseUrl", "https://www.saucedemo.com/");
        page.navigate(baseUrl);

        // Login Page
        page.locator("#user-name").fill("standard_user");
        page.locator("#password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Inventory Page Loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add Backpack to Cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Verify Cart Item Count
        assertThat(page.locator("[data-test='shopping-cart-badge']")).hasText("1");

        // Open Cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Cart Page Loaded
        assertThat(page).hasURL(Pattern.compile(".*cart.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Verify Product Name in Cart
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Proceed to Checkout
        page.locator("#checkout").click();

        // Checkout Page Loaded
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-one.html"));
        assertThat(page.locator("#first-name")).isVisible();

        // Fill Customer Data
        page.locator("#first-name").fill("Jaqueline");
        page.locator("#last-name").fill("QA");
        page.locator("#postal-code").fill("18150-000");

        // Continue Checkout
        page.locator("#continue").click();

        // Overview Page Loaded
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-two.html"));
        assertThat(page.locator("[data-test='inventory-item-name']")).isVisible();

        // Verify Product Name in Overview
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Finish Purchase
        page.locator("#finish").click();

        // Complete Page Loaded
        assertThat(page).hasURL(Pattern.compile(".*checkout-complete.html"));
        assertThat(page.locator("[data-test='complete-header']")).isVisible();

        // Verify Success Message
        assertThat(page.locator("[data-test='complete-header']")).hasText("Thank you for your order!");
    }
}
