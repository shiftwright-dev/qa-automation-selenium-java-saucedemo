package br.com.qa.tests;

import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PurchaseTest extends SandboxTest {

    @Test
    @DisplayName("Deve realizar compra com sucesso")
    void shouldCompletePurchaseSuccessfully() {
        // Navigate to base URL
        page.navigate("https://www.saucedemo.com/");

        // Login
        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Verify inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add backpack to cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Verify cart item count is "1"
        assertThat(page.locator("[data-test='shopping-cart-badge']")).hasText("1");

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify cart page is loaded
        assertThat(page).hasURL(Pattern.compile(".*cart.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Verify product name in cart
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Proceed to checkout
        page.locator("#checkout").click();

        // Verify checkout page is loaded
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-one.html"));
        assertThat(page.locator("#first-name")).isVisible();

        // Fill customer data
        page.locator("#first-name").fill("Jaqueline");
        page.locator("#last-name").fill("QA");
        page.locator("#postal-code").fill("18150-000");

        // Continue checkout
        page.locator("#continue").click();

        // Verify overview page is loaded
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-two.html"));
        assertThat(page.locator("[data-test='inventory-item-name']")).isVisible();
        assertThat(page.locator("#finish")).isVisible();

        // Verify product name
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Finish purchase
        page.locator("#finish").click();

        // Verify complete page is loaded
        assertThat(page).hasURL(Pattern.compile(".*checkout-complete.html"));
        assertThat(page.locator("[data-test='complete-header']")).isVisible();

        // Verify success message
        assertThat(page.locator("[data-test='complete-header']")).hasText("Thank you for your order!");
    }
}
