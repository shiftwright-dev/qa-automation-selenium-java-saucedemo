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
        // Navigate to the base URL
        page.navigate("https://www.saucedemo.com/");

        // Login
        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Verify Inventory Page is loaded
        assertThat(page).hasURL(Pattern.compile("inventory.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add Backpack to Cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Verify cart item count is "1"
        assertThat(page.locator("[data-test='shopping-cart-badge']")).hasText("1");

        // Open Cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify Cart Page is loaded
        assertThat(page).hasURL(Pattern.compile("cart.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Verify product name in cart
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Proceed to checkout
        page.locator("#checkout").click();

        // Verify Checkout Page is loaded
        assertThat(page).hasURL(Pattern.compile("checkout-step-one.html"));
        assertThat(page.locator("#first-name")).isVisible();

        // Fill customer data
        page.getByPlaceholder("First Name").fill("Jaqueline");
        page.getByPlaceholder("Last Name").fill("QA");
        page.getByPlaceholder("Zip/Postal Code").fill("18150-000");

        // Continue checkout
        page.locator("#continue").click();

        // Verify Checkout Overview Page is loaded
        assertThat(page).hasURL(Pattern.compile("checkout-step-two.html"));
        assertThat(page.locator("[data-test='inventory-item-name']")).isVisible();
        assertThat(page.locator("#finish")).isVisible();

        // Verify product name in overview
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Finish purchase
        page.locator("#finish").click();

        // Verify Checkout Complete Page is loaded
        assertThat(page).hasURL(Pattern.compile("checkout-complete.html"));
        assertThat(page.locator("[data-test='complete-header']")).isVisible();

        // Verify success message
        assertThat(page.locator("[data-test='complete-header']")).hasText("Thank you for your order!");
    }
}
