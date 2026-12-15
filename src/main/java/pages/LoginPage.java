package pages;

import drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

public class LoginPage {

    public LoginPage() {

        AppiumDriver driver = DriverManager.getDriver();

        if (driver == null) {
            throw new RuntimeException(
                    "Driver is not initialized before creating LoginPage."
            );
        }

        PageFactory.initElements(driver, this);
    }

    // ==================================================
    // LOGIN ELEMENTS
    // ==================================================

    @FindBy(css = "[formcontrolname='userId']")
    private WebElement username;

    @FindBy(css = "[formcontrolname='password']")
    private WebElement password;

    @FindBy(xpath = "//button[@type='submit' and .//span[normalize-space()='LOG IN']]")
    private WebElement loginButton;


    // ==================================================
    // CONCURRENT LOGIN POPUP
    // ==================================================

    @FindBy(xpath = "//mat-dialog-container[.//*[contains(normalize-space(), 'Concurrent login detected')]]")
    private WebElement concPopUp;

    @FindBy(xpath = "//button[.//span[normalize-space()='Yes']]")
    private WebElement yesButton;


    // ==================================================
    // SECRET ANSWER PAGE
    // ==================================================

    @FindBy(xpath = "//span[@class='page-title module-title-font']")
    private WebElement secretPage;

    @FindBy(css = "input[formcontrolname='secretAnswer']")
    private WebElement secretAnswer;

    @FindBy(xpath = "//button[@type='submit' and @nxbutton='block primary']")
    private WebElement submitBtn;


    // ==================================================
    // LOGIN ACTIONS
    // ==================================================

    public void enterUsername(String value) {

        WaitUtils.waitForVisibility(username);

        username.click();
        username.clear();
        username.sendKeys(value);

        System.out.println(
                "USERNAME ENTERED IN UI: [" + value + "]"
        );
    }


    public void enterPassword(String value) {

        WaitUtils.waitForVisibility(password);

        password.click();
        password.clear();
        password.sendKeys(value);
    }


    public void clickLogin() {

        WaitUtils.waitForVisibility(loginButton);

        WaitUtils.clickUsingJavaScript(loginButton);

        System.out.println("LOGIN button clicked");
    }

// --------------------------------------------------
// Password Expiry Popup
// --------------------------------------------------

    @FindBy(xpath =
            "//*[normalize-space()='Password Expiring Soon!']")
    private WebElement passwordExpiryPopup;

    @FindBy(xpath = "//button[contains(normalize-space(.),'NO')]")
    private WebElement passwordExpiryNoButton;

    @FindBy(xpath =
            "//button[.//span[normalize-space()='YES']]")
    private WebElement passwordExpiryYesButton;

    private final By passwordExpiryPopupLocator =
            By.xpath(
                    "//*[contains(normalize-space(),'Password Expiring Soon!')]"
            );
    private final By passwordExpiryNoButtonLocator =
            By.xpath(
                    "//*[contains(normalize-space(),'Password Expiring Soon!')]" +
                            "/ancestor::*[.//button[.//span[normalize-space()='NO']]][1]" +
                            "//button[.//span[normalize-space()='NO']]"
            );
    // ==================================================
    // LOGIN RESULT CHECKS
    // ==================================================
    public boolean isPasswordExpiryPopupDisplayed() {

        return WaitUtils.isElementDisplayed(
                passwordExpiryPopup
        );
    }
    public void dismissPasswordExpiryPopup() {

        try {

            WebElement noButton =
                    WaitUtils.waitForClickability(
                            passwordExpiryNoButton
                    );

            noButton.click();

            WaitUtils.waitForOverlayToDisappear();

            System.out.println(
                    "Password expiry popup dismissed with NO."
            );

        } catch (TimeoutException e) {

            System.out.println(
                    "Password expiry popup not displayed. Continuing..."
            );
        }
    }
    public boolean loggedInErr() {

        return WaitUtils.isElementDisplayed(
                By.cssSelector("[context='context-error']")
        );
    }


    public boolean waitForConcurrentLogin() {

        return WaitUtils.isElementDisplayed(
                By.xpath(
                        "//mat-dialog-container[.//*[contains(normalize-space(), 'Concurrent login detected')]]"
                )
        );
    }


    public boolean isHomePageDisplayed() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                            DriverManager.getDriver(),
                            Duration.ofSeconds(60)
                    );

            return wait.until(
                    ExpectedConditions.urlContains("/home")
            );

        } catch (Exception e) {

            return false;
        }
    }


    // ==================================================
    // CONCURRENT LOGIN HANDLING
    // ==================================================

    public void concurYes() {

        WaitUtils.waitForVisibility(yesButton);

        WaitUtils.clickUsingJavaScript(yesButton);

        System.out.println(
                "Concurrent login - YES clicked"
        );
    }


    public boolean secretPageVal() {

        return WaitUtils.isElementDisplayed(
                By.xpath(
                        "//span[@class='page-title module-title-font']"
                )
        );
    }


    public void secretAns(String value) {

        WaitUtils.waitForVisibility(secretAnswer);

        secretAnswer.click();
        secretAnswer.clear();
        secretAnswer.sendKeys(value);
    }


    public void secretSubmit() {

        WaitUtils.waitForVisibility(submitBtn);

        WaitUtils.clickUsingJavaScript(submitBtn);

        System.out.println(
                "Secret answer submitted"
        );
    }


    public void checkSecretAnswerErrors() {

        WebDriver driver =
                DriverManager.getDriver();

        String value =
                secretAnswer.getDomProperty("value");

        System.out.println(
                "Secret answer field value present: "
                        + (value != null && !value.isEmpty())
        );
    }


    public void spinnerDisappear() {

        WaitUtils.waitForLoaderToDisappear();
    }


    public void handleConcurrentLogin(String answer) {

        System.out.println(
                "Handling concurrent login..."
        );

        concurYes();

        secretAns(answer);

        secretSubmit();

        spinnerDisappear();
    }


    // ==================================================
    // WAIT FOR LOGIN RESULT
    // ==================================================

    public String waitForSuccessfulLogin() {

        return WaitUtils.waitForCondition(driver -> {

            String url = driver.getCurrentUrl();

            boolean concurrentPresent =
                    !driver.findElements(
                            By.xpath(
                                    "//mat-dialog-container[.//*[contains(normalize-space(), 'Concurrent login detected')]]"
                            )
                    ).isEmpty();

            System.out.println(
                    "Login check - URL: " + url
            );

            System.out.println(
                    "Concurrent dialog: "
                            + concurrentPresent
            );

            if (url != null && url.contains("/home")) {
                return "HOME";
            }

            if (concurrentPresent) {
                return "CONCURRENT";
            }

            return null;

        }, 60);
    }


    // ==================================================
    // LOGIN ERROR
    // ==================================================

    public boolean waitForLoginError() {

        WebDriverWait wait =
                new WebDriverWait(
                        DriverManager.getDriver(),
                        Duration.ofSeconds(30)
                );

        try {

            return wait.until(
                    driver ->
                            !driver.findElements(
                                    By.cssSelector(
                                            "[context='context-error']"
                                    )
                            ).isEmpty()
            );

        } catch (Exception e) {

            return false;
        }
    }


    // ==================================================
    // WAIT FOR HOME PAGE
    // ==================================================

    public boolean waitForHomePage() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                            DriverManager.getDriver(),
                            Duration.ofSeconds(60)
                    );

            return wait.until(
                    ExpectedConditions.urlContains("/home")
            );

        } catch (Exception e) {

            return false;
        }
    }
}