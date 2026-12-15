package drivers;

import config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    public static ThreadLocal<AppiumDriver> driver =
            new ThreadLocal<>();

    public static void initializeDriver() {

        String execution =
                ConfigReader.get("execution");

        if (execution.equalsIgnoreCase("sauce")) {

            createSauceDriver();

        } else {

            throw new RuntimeException(
                    "Unsupported execution type: " + execution);
        }
    }

    private static void createSauceDriver() {

        try {

            UiAutomator2Options options =
                    new UiAutomator2Options();

            options.setPlatformName(
                    ConfigReader.getSauce("saucePlatformName"));

            options.setAutomationName(
                    ConfigReader.getSauce("sauceAutomationName"));

            options.setDeviceName(
                    ConfigReader.getSauce("sauceDeviceName"));

            options.setPlatformVersion(
                    ConfigReader.getSauce("saucePlatformVersion"));

            options.setCapability(
                    "browserName",
                    "Chrome");

            // Sauce Labs options
            Map<String, Object> sauceOptions =
                    new HashMap<>();

            sauceOptions.put(
                    "username",
                    ConfigReader.getSauce("sauceUsername"));

            sauceOptions.put(
                    "accessKey",
                    ConfigReader.getSauce("sauceAccessKey"));

            sauceOptions.put(
                    "appiumVersion",
                    ConfigReader.getSauce("sauceAppiumVersion"));

            options.setCapability(
                    "sauce:options",
                    sauceOptions);

            String sauceUrl =
                    ConfigReader.getSauce("sauceUrl");

            AppiumDriver appiumDriver =
                    new AndroidDriver(
                            URI.create(sauceUrl).toURL(),
                            options);

            driver.set(appiumDriver);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to initialize Sauce Labs Android driver",
                    e);
        }
    }

    public static AppiumDriver getDriver() {

        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();
            driver.remove();
        }
    }
}