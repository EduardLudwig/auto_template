package pages;

import base.BasePage;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import utils.Timeouts;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class StartPage extends BasePage {

    private final SelenideElement acceptCookieButton = $(byXpath("//*[@id='ui-button-primary_accept']"));
    private final SelenideElement loginButton = $(byXpath("//div[@class='header__login']/span"));
    private final SelenideElement startButton = $(byXpath("//*[@id='ui-button-primary_start']"));
    private final SelenideElement bookDemoButton = $(byXpath("//*[@id='ui-button-secondary_book_demo']"));

    @Step("Click 'Accept' cookie")
    public StartPage closeCookie() {
        click(acceptCookieButton, Timeouts.LONG);
        return this;
    }

    @Step("Click 'Start' to go to sign up")
    public StartPage goToSignUp() throws InterruptedException {
        Thread.sleep(2500);
        scrollToAndClick(startButton);
        return this;
    }
}
