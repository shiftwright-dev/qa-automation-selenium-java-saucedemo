package br.com.qa.tests;

import com.microsoft.playwright.Locator;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AlternativeFlowTest extends SandboxTest {

    private void login(String username, String password) {
        page.navigate("https://www.saucedemo.com/");
        page.getByPlaceholder("Username").fill(username);
        page.getByPlaceholder("Password").fill(password);
        page.locator("[data-test='login-button']").click();
    }

    @Test
    @DisplayName("Deve permitir remover produto após adicioná-lo ao carrinho")
    void shouldRemoveProductFromCart() {
        login("standard_user", "secret_sauce");

        // Verify inventory page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add backpack to cart
        page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();

        // Verify cart item count is "1"
        Locator badge = page.locator("[data-test='shopping-cart-badge']");
        assertThat(badge).hasText("1");

        // Remove backpack from cart
        page.locator("[data-test='remove-sauce-labs-backpack']").click();

        // Verify cart badge is not displayed
        assertThat(badge).isHidden();
    }

    @Test
    @DisplayName("Deve permitir voltar às compras a partir do carrinho")
    void shouldContinueShoppingFromCart() {
        login("standard_user", "secret_sauce");

        // Verify inventory page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add backpack to cart
        page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify cart page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*cart.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Verify product name is "Sauce Labs Backpack"
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Continue shopping
        page.locator("[data-test='continue-shopping']").click();

        // Verify inventory page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();
    }
}
