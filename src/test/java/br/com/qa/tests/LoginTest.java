package br.com.qa.tests;

import com.microsoft.playwright.options.AriaRole;
import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends SandboxTest {

    private static final String BASE_URL = System.getProperty("baseUrl", "https://www.saucedemo.com/");

    @Test
    @DisplayName("Deve realizar login com credenciais válidas")
    void shouldLoginWithValidCredentials() {
        page.navigate(BASE_URL);

        page.getByPlaceholder("Username").fill("standard_user");
        page.getByPlaceholder("Password").fill("secret_sauce");
        page.locator("#login-button").click();

        // Verify that the inventory page is loaded
        assertThat(page).hasURL(Pattern.compile(".*inventory.html.*"));
        assertThat(page.locator("[data-test='title']")).isVisible();
    }

    @ParameterizedTest(name = "{index} - Usuário: {0}")
    @CsvSource(
            value = {
                    "'NULL' | secret_sauce | Epic sadface: Username is required",
                    "standard_user | 'NULL' | Epic sadface: Password is required",
                    "invalid_user | invalid_password | Epic sadface: Username and password do not match any user in this service",
                    "locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out."
            },
            delimiter = '|',
            nullValues = "NULL"
    )
    @DisplayName("Deve validar cenários de exceção no login")
    void shouldValidateLoginExceptions(
            String username,
            String password,
            String expectedMessage
    ) {
        page.navigate(BASE_URL);

        page.getByPlaceholder("Username").fill(username == null ? "" : username);
        page.getByPlaceholder("Password").fill(password == null ? "" : password);
        page.locator("#login-button").click();

        // Verify error message is displayed and has the expected text
        assertThat(page.locator("[data-test='error']")).isVisible();
        assertThat(page.locator("[data-test='error']")).hasText(expectedMessage);
    }
}
