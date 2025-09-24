package pages;

import utils.RegistrationDataGenerator;
import base.BasePage;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import tools.googleautorization.GmailHelper;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static tools.googleautorization.GmailHelper.getLastEmailBody;

public class RegistrationPage extends BasePage {
    private final SelenideElement firstNameInput = $(byXpath("//*[@id='ui-field-text_first_name']"));
    private final SelenideElement lastNameInput = $(byXpath("//*[@id='ui-field-text_last_name']"));
    private final SelenideElement emailInput = $(byXpath("//*[@id='ui-field-email_email']"));
    private final SelenideElement passwordInput = $(byXpath("//*[@id='ui-field-password_password']"));
    private final SelenideElement repeatPasswordInput = $(byXpath("//*[@id='ui-field-password_password_confirm']"));
    private final SelenideElement acceptTermsOfUse = $(byXpath(
            "//input[@id='ui-switch-accept_terms_of_use']/..//*[@class='switch__slider']"));
    private final SelenideElement acceptPrivacy = $(byXpath(
            "//input[@id='ui-switch-accept_privacy']/..//*[@class='switch__slider']"));
    private final SelenideElement signUpButton = $(byXpath("//*[@id='ui-button-primary_sign_up']"));
    private final SelenideElement enterCodeInput = $(byXpath("//input[@class='otp__input']"));
    private final SelenideElement loginButtonAfterCode = $(byXpath("//*[@id='ui-button-primary_login']"));
    private static final String password = "12345678Q";
    private String registeredEmail;
    private String registeredPassword;
    private String registeredFirstName;

    @Step("Заполнение регистрационных данных с отправкой формы")
    public RegistrationPage fillingInRegistrationData() {
        String email = RegistrationDataGenerator.generateEmail();
        String firstName = RegistrationDataGenerator.generateFirstName();
        String lastName = RegistrationDataGenerator.generateLastName();
        this.registeredEmail = email;
        return getRegistrationPage(email, firstName, lastName);
    }
    @Step("Заполнение регистрационных данных ")
    public RegistrationPage fillingInRegistrationDataNewUser(String email) {
        int plusIndex = email.indexOf('+');
        int atIndex = email.indexOf('@');
        String middle = email.substring(plusIndex + 1, atIndex);
        String firstName = "testUser" + middle;
        String lastName = firstName;
        this.registeredFirstName = firstName;
        return getRegistrationPage(email, firstName, lastName);
    }

    private RegistrationPage getRegistrationPage(String email, String firstName, String lastName) {
        this.registeredPassword = password;
        setValue(firstNameInput, firstName);
        setValue(lastNameInput, lastName);
        setValue(emailInput, email);
        setValue(passwordInput, password);
        setValue(repeatPasswordInput, password);
        scrollToAndClick(acceptTermsOfUse);
        scrollToAndClick(acceptPrivacy);
        scrollToAndClick(signUpButton);
        return this;
    }

    public String getRegisteredEmail() {
        return registeredEmail;
    }
    public String getRegisteredFirstName() {
        return registeredFirstName;
    }

    public String getRegisteredPassword() {
        return registeredPassword;
    }
    @Step("Ввод кода подтверждения из письма")
    public RegistrationPage enterRegistrationCode() throws Exception {
        Thread.sleep(45000);
        String emailContent = getLastEmailBody();
        String verificationCode = GmailHelper.extractVerificationCode(emailContent);
        System.out.println("🔐 Код подтверждения из письма: " + verificationCode);
        setValue(enterCodeInput,verificationCode);
        click(loginButtonAfterCode, Duration.ofSeconds(15));
        return this;
    }

}