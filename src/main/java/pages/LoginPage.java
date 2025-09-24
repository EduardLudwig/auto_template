package pages;

import base.BasePage;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import utils.Timeouts;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    private final SelenideElement emailInput = $(byXpath("//*[@id='ui-field-email_email']"));
    private final SelenideElement passwordInput = $(byXpath("//*[@id='ui-field-password_password']"));
    private final SelenideElement loginButton = $(byXpath("//*[@id='ui-button-primary_log_in']"));
    private final SelenideElement forgotPasswordButton = $(byXpath("//*[@id='ui-button-secondary_forgot_password']"));
    private final SelenideElement signUpButton = $(byXpath("//*[@href='/signup']"));

    @Step("Ввести email: email")
    public LoginPage enterEmail(String email, Duration aLong) {
        setValue(emailInput, email);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage enterPassword(String password) {
        setValue(passwordInput, password);
        return this;
    }

    @Step("Нажать кнопку входа")
    public LoginPage clickLogin() {
        scrollToAndClick(loginButton);
        return this;
    }
    @Step("Выполнить логин с использование эмейла и пароля")
    public LoginPage loginAs(String email, String password) {
        System.out.println(email);
        System.out.println(password);
        return enterEmail(email, Timeouts.LONG)
                .enterPassword(password)
                .clickLogin();
    }
    @Step("Перейти на форму регистрации")
    public LoginPage goToRegistrationForm() {
        scrollToAndClick(signUpButton);
        return this;
    }
}
