package tests.base;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.RegistrationPage;
import pages.StartPage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

import static com.codeborne.selenide.Selenide.open;

public abstract class BaseTest {

    private RemoteWebDriver driver;
    protected LoginPage loginPage = new LoginPage();
    protected RegistrationPage registrationPage = new RegistrationPage();
    protected StartPage startPage = new StartPage();


    @BeforeClass(alwaysRun = true)
    public void globalConfig() {
        Configuration.browser = "chrome";
        Configuration.timeout = Long.parseLong(System.getProperty("timeoutMs", "15000"));
        Configuration.pageLoadTimeout = Long.parseLong(System.getProperty("pageLoadMs", "15000"));
        Configuration.pageLoadStrategy = "normal";
        Configuration.webdriverLogsEnabled = true;

        com.codeborne.selenide.logevents.SelenideLogger.addListener(
                "allure", new AllureSelenide().screenshots(true).savePageSource(false)
        );
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws MalformedURLException {
        String runMode = System.getProperty("runMode", "remote"); // local | remote
        ChromeOptions options = chromeOptions();

        if ("local".equalsIgnoreCase(runMode)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
        } else {
            String remoteUrl = System.getProperty("remoteUrl", "http://localhost:4444/wd/hub");
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability(CapabilityType.BROWSER_NAME, "chrome");
            caps.setCapability(CapabilityType.BROWSER_VERSION, System.getProperty("browserVersion", "128.0"));
            caps.setCapability("selenoid:options", Map.of(
                    "enableVNC", Boolean.parseBoolean(System.getProperty("enableVNC", "true")),
                    "enableVideo", Boolean.parseBoolean(System.getProperty("enableVideo", "false"))
            ));
            driver = new RemoteWebDriver(new URL(remoteUrl), caps.merge(options));
            driver.setFileDetector(new LocalFileDetector());
        }

        WebDriverRunner.setWebDriver(driver);
        driver.manage().window().maximize();

        String baseUrl = System.getProperty("url", "https://google.com");
        open(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!result.isSuccess() && WebDriverRunner.hasWebDriverStarted()) {
            try {
                byte[] bytes = ((TakesScreenshot) WebDriverRunner.getWebDriver())
                        .getScreenshotAs(OutputType.BYTES);
                Allure.getLifecycle().addAttachment("screenshot", "image/png", "png", bytes);
            } catch (Throwable ignored) {}
        }
        try { WebDriverRunner.closeWebDriver(); } catch (Throwable ignored) {}
        driver = null;
    }

    private static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "normal");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--disable-cache",
                "--disable-application-cache",
                "--disk-cache-size=0",
                "--incognito",
                "--disable-blink-features=AutofillServerCommunication",
                "--disable-features=AutofillCreditCardSigninPromo"
        );
        return options;
    }
}
