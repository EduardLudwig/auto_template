package tests;

import tests.base.BaseTest;
import org.testng.annotations.Test;

public class TemplateTests extends BaseTest {
    @Test
    public void RegistrationTest() throws Exception {
        startPage
                .closeCookie()
                .goToSignUp();
        loginPage.goToRegistrationForm();
        registrationPage
                .fillingInRegistrationData()
                .enterRegistrationCode();
        loginPage.loginAs(
                registrationPage.getRegisteredEmail(),
                registrationPage.getRegisteredPassword()
        );
    }
}
