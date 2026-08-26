package br.com.qa.tests;

import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

class CartTest extends SandboxTest {

    @Test
    @DisplayName("Deve adicionar produto ao carrinho")
    void shouldAddProductToCart() {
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

        // Assert cart item count is "1"
        assertThat(page.locator("[data-test='shopping-cart-badge']")).hasText("1");

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Assert cart page is loaded
        assertThat(page).hasURL(Pattern.compile(".*cart.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Assert product is present in cart
        assertThat(page.locator("[data-test='inventory-item']")).isVisible();

        // Assert product name is "Sauce Labs Backpack"
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");
    }
}
