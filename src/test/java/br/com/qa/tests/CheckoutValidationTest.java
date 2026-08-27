package br.com.qa.tests;

import com.microsoft.playwright.options.AriaRole;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutValidationTest extends SandboxTest {

    @BeforeEach
    void navigateToCheckout() {
        page.navigate("https://www.saucedemo.com/");

        // Login
        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("[data-test='login-button']").click();

        // Verify inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*/inventory.html"));

        // Add backpack to cart
        page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();

        // Open cart
        page.locator("[data-test='shopping-cart-link']").click();

        // Verify cart page is loaded
        assertThat(page).hasURL(Pattern.compile(".*/cart.html"));

        // Proceed to checkout
        page.locator("[data-test='checkout']").click();

        // Verify checkout page is loaded
        assertThat(page).hasURL(Pattern.compile(".*/checkout-step-one.html"));
    }

    @Test
    @DisplayName("Deve impedir checkout sem nome")
    void shouldRequireFirstName() {
        page.getByPlaceholder("Last Name").fill("QA");
        page.getByPlaceholder("Zip/Postal Code").fill("18150-000");

        page.locator("[data-test='continue']").click();

        assertThat(page.locator("[data-test='error']")).hasText("Error: First Name is required");
    }

    @Test
    @DisplayName("Deve impedir checkout sem sobrenome")
    void shouldRequireLastName() {
        page.getByPlaceholder("First Name").fill("Jaqueline");
        page.getByPlaceholder("Zip/Postal Code").fill("18150-000");

        page.locator("[data-test='continue']").click();

        assertThat(page.locator("[data-test='error']")).hasText("Error: Last Name is required");
    }

    @Test
    @DisplayName("Deve impedir checkout sem CEP")
    void shouldRequirePostalCode() {
        page.getByPlaceholder("First Name").fill("Jaqueline");
        page.getByPlaceholder("Last Name").fill("QA");

        page.locator("[data-test='continue']").click();

        assertThat(page.locator("[data-test='error']")).hasText("Error: Postal Code is required");
    }
}
