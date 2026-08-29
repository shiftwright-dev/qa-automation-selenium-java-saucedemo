package br.com.qa.tests;

import com.microsoft.playwright.Locator;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

        // Verify login success and inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html"));

        // Add backpack to cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Verify cart item count
        Locator shoppingCartBadge = page.locator("[data-test='shopping-cart-badge']");
        assertThat(shoppingCartBadge).hasText("1");
        assertEquals(
                "1",
                shoppingCartBadge.textContent(),
                "O carrinho deveria conter um produto."
        );

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify Cart page is loaded
        assertThat(page).hasURL(Pattern.compile(".*cart.html"));
        Locator pageTitle = page.locator("[data-test='title']");
        assertThat(pageTitle).isVisible();
        assertTrue(
                page.url().contains("cart.html") && pageTitle.isVisible(),
                "A página do carrinho deveria ser exibida."
        );

        // Verify item is present in cart
        Locator cartItem = page.locator("[data-test='inventory-item']");
        assertThat(cartItem).isVisible();
        assertTrue(
                cartItem.isVisible(),
                "O produto deveria estar presente no carrinho."
        );

        // Verify product name
        Locator backpackName = page.locator("[data-test='inventory-item-name']");
        assertThat(backpackName).hasText("Sauce Labs Backpack");
        assertEquals(
                "Sauce Labs Backpack",
                backpackName.textContent(),
                "O produto adicionado ao carrinho não corresponde ao esperado."
        );
    }
}
