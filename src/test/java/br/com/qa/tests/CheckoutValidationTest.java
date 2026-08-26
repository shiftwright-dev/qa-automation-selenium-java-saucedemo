package br.com.qa.tests;

import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutValidationTest extends SandboxTest {

    @BeforeEach
    void navigateToCheckout() {
        // Navigate to the base URL
        page.navigate("https://www.saucedemo.com/");

        // Log in
        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Verify inventory page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*inventory.html"));
        assertThat(page.locator("[data-test='title']")).isVisible();

        // Add backpack to cart
        page.locator("#add-to-cart-sauce-labs-backpack").click();

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify cart page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*cart.html"));

        // Proceed to checkout
        page.locator("#checkout").click();

        // Verify checkout page is loaded
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*checkout-step-one.html"));
    }

    @Test
    @DisplayName("Deve impedir checkout sem nome")
    void shouldRequireFirstName() {
        page.getByPlaceholder("Last Name").fill("QA");
        page.getByPlaceholder("Zip/Postal Code").fill("18150-000");

        page.locator("#continue").click();

        assertThat(page.locator("[data-test='error']")).hasText("Error: First Name is required");
    }

    @Test
    @DisplayName("Deve impedir checkout sem sobrenome")
    void shouldRequireLastName() {
        page.getByPlaceholder("First Name").fill("Jaqueline");
        page.getByPlaceholder("Zip/Postal Code").fill("18150-000");

        page.locator("#continue").click();

        assertThat(page.locator("[data-test='error']")).hasText("Error: Last Name is required");
    }

    @Test
    @DisplayName("Deve impedir checkout sem CEP")
    void shouldRequirePostalCode() {
        page.getByPlaceholder("First Name").fill("Jaqueline");
        page.getByPlaceholder("Last Name").fill("QA");

        page.locator("#continue").click();

        assertThat(page.locator("[data-test='error']")).hasText("Error: Postal Code is required");
    }
}
