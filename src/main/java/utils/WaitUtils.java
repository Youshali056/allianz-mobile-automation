package utils;

import drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

public class WaitUtils {

    private static WebDriver driver;
    private static WebDriverWait wait;

    private static final int DEFAULT_TIMEOUT = 30;
    private static final int SHORT_TIMEOUT = 5;

    /**
     * Initialize WebDriverWait.
     */
    public static void initialize() {

        driver = DriverManager.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(DEFAULT_TIMEOUT)
        );
    }

    /**
     * Wait until WebElement is visible.
     */
    public static WebElement waitForVisibility(WebElement element) {

        return wait.until(
                ExpectedConditions.visibilityOf(element)
        );
    }

    /**
     * Wait until WebElement is clickable.
     */
    public static WebElement waitForClickability(WebElement element) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(element)
        );
    }

    /**
     * Wait until element identified by By locator is clickable.
     */
    public static WebElement waitForClickability(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    /**
     * Wait until element identified by By locator is visible.
     */
    public static WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }


    /**
     * Wait until loader disappears.
     */
    public static void waitForLoaderToDisappear() {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.cssSelector(".spinner__body")
                )
        );
    }

    /**
     * Check whether an element becomes visible within short timeout.
     */
    public static boolean isElementDisplayed(WebElement element) {

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(SHORT_TIMEOUT)
                    );

            return shortWait
                    .until(ExpectedConditions.visibilityOf(element))
                    .isDisplayed();

        } catch (TimeoutException | NoSuchElementException e) {

            return false;
        }
    }

    /**
     * Wait until Angular CDK overlay disappears.
     */
    public static void waitForOverlayToDisappear() {

        WebDriverWait overlayWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(DEFAULT_TIMEOUT)
                );

        By overlay = By.cssSelector(
                "div.cdk-overlay-backdrop.cdk-overlay-backdrop-showing"
        );

        overlayWait.until(
                ExpectedConditions.invisibilityOfElementLocated(overlay)
        );
    }

    /**
     * Wait until WebElement becomes invisible.
     */
    public static void waitForInvisibility(WebElement element) {

        wait.until(
                ExpectedConditions.invisibilityOf(element)
        );
    }

    /**
     * Wait until element identified by By locator becomes invisible.
     */
    public static void waitForInvisibility(By locator) {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    /**
     * Wait until page document is completely loaded.
     */
    public static void waitForPageToLoad() {

        wait.until(webDriver ->
                ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
    }
    public static void clickNextButton() {

        By nextButtonLocator =
                By.xpath(
                        "//button[.//*[normalize-space()='NEXT']]"
                );

        WebElement nextButton = wait.until(driver -> {

            for (WebElement button :
                    driver.findElements(nextButtonLocator)) {

                if (button.isDisplayed() && button.isEnabled()) {
                    return button;
                }
            }

            return null;
        });

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        nextButton
                );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        nextButton
                );

        waitForLoaderToDisappear();

        System.out.println("NEXT button clicked successfully.");
    }

    private void selectDropdownOption(By dropdownLocator, String optionText) {

        WebElement dropdown =
                WaitUtils.waitForClickability(dropdownLocator);

        WaitUtils.clickUsingJavaScript(dropdown);

        By optionLocator =
                By.xpath(
                        "//nx-dropdown-item[normalize-space()='" +
                                optionText + "']"
                );

        WebElement option =
                WaitUtils.waitForClickability(optionLocator);

        WaitUtils.clickUsingJavaScript(option);

        System.out.println("Selected dropdown value: " + optionText);
    }

    public static <T> T waitForCondition(
            Function<WebDriver, T> condition,
            int timeoutInSeconds) {

        WebDriverWait customWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeoutInSeconds)
                );

        return customWait.until(condition);
    }
    public static boolean isElementDisplayed(By locator) {

        try {
            return !driver.findElements(locator).isEmpty()
                    && driver.findElement(locator).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }
    public static void clickUsingJavaScript(WebElement element) {

        WebElement clickableElement =
                wait.until(ExpectedConditions.elementToBeClickable(element));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        clickableElement
                );
    }
    /**
     * Wait until URL contains expected text.
     */
    public static boolean waitForUrlContains(String expectedUrl) {

        try {

            return wait.until(
                    ExpectedConditions.urlContains(expectedUrl)
            );

        } catch (TimeoutException e) {

            return false;
        }
    }
}