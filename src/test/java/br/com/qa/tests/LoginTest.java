package br.com.qa.tests;

import dev.shiftwright.sandbox.SandboxTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends SandboxTest {

    @BeforeEach
    void setUp() {
        page.context().clearCookies();
        page.navigate("https://www.saucedemo.com/");
    }

    @Test
    @DisplayName("Deve realizar login com credenciais válidas")
    void shouldLoginWithValidCredentials() {
        login("standard_user", "secret_sauce");

        // A página de produtos deveria ser exibida após o login.
        assertThat(page).hasURL(Pattern.compile(".*/inventory\\.html"));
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
        login(
                username == null ? "" : username,
                password == null ? "" : password
        );

        // A mensagem de erro deveria ser exibida.
        assertThat(page.locator("[data-test='error']")).isVisible();
        // A mensagem de erro apresentada não corresponde ao esperado.
        assertThat(page.locator("[data-test='error']")).hasText(expectedMessage);
    }

    private void login(String username, String password) {
        page.locator("#user-name").fill(username);
        page.locator("#password").fill(password);
        page.locator("#login-button").click();
    }
}
