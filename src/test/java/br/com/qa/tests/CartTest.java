package br.com.qa.tests;

import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartTest extends SandboxTest {

    @Test
    @DisplayName("Deve adicionar produto ao carrinho")
    void shouldAddProductToCart() {
        String baseUrl = System.getProperty("baseUrl", "https://www.saucedemo.com/");
        page.navigate(baseUrl);

        // Login
        page.locator("#user-name").fill("standard_user");
        page.locator("#password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Add backpack to cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Verify cart item count
        assertThat(page.locator("[data-test='shopping-cart-badge']")).hasText("1");

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify cart page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile("cart\\.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Verify item is present in cart
        assertThat(page.locator("[data-test='inventory-item']")).isVisible();

        // Verify product name
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");
    }
}
