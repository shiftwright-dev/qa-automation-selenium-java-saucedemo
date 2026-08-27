package br.com.qa.tests;

import com.microsoft.playwright.Locator;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

class CartTest extends SandboxTest {

    @Test
    @DisplayName("Deve adicionar produto ao carrinho")
    void shouldAddProductToCart() {
        // Navigate to the base URL
        page.navigate("https://www.saucedemo.com/");

        // Login
        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Verify login is successful and inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html"));

        // Add backpack to cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Assert cart item count is "1"
        Locator shoppingCartBadge = page.locator("[data-test='shopping-cart-badge']");
        assertThat(shoppingCartBadge).hasText("1");

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Assert cart page is loaded
        assertThat(page).hasURL(Pattern.compile(".*cart.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Assert product is present in the cart
        Locator cartItem = page.locator("[data-test='inventory-item']");
        assertThat(cartItem).isVisible();

        // Assert product name matches "Sauce Labs Backpack"
        Locator productName = page.locator("[data-test='inventory-item-name']");
        assertThat(productName).hasText("Sauce Labs Backpack");
    }
}
