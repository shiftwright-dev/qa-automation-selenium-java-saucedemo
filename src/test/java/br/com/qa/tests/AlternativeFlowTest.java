package br.com.qa.tests;

import com.microsoft.playwright.options.AriaRole;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AlternativeFlowTest extends SandboxTest {

    private void login(String username, String password) {
        page.navigate("https://www.saucedemo.com/");
        page.locator("[data-test='username']").fill(username);
        page.locator("[data-test='password']").fill(password);
        page.locator("[data-test='login-button']").click();
    }

    @Test
    @DisplayName("Deve permitir remover produto após adicioná-lo ao carrinho")
    void shouldRemoveProductFromCart() {
        login("standard_user", "secret_sauce");

        // Verify inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add backpack to cart
        page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();

        // Verify cart item count is "1"
        assertThat(page.locator("[data-test='shopping-cart-badge']")).hasText("1");

        // Remove backpack from cart
        page.locator("[data-test='remove-sauce-labs-backpack']").click();

        // Verify cart badge is not displayed
        assertThat(page.locator("[data-test='shopping-cart-badge']")).isHidden();
    }

    @Test
    @DisplayName("Deve permitir voltar às compras a partir do carrinho")
    void shouldContinueShoppingFromCart() {
        login("standard_user", "secret_sauce");

        // Verify inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add backpack to cart
        page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify cart page is loaded
        assertThat(page).hasURL(Pattern.compile(".*cart.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Verify product name
        assertThat(page.locator("[data-test='inventory-item-name']")).hasText("Sauce Labs Backpack");

        // Continue shopping
        page.locator("[data-test='continue-shopping']").click();

        // Verify inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();
    }
}
