package tests;

import config.ConfigReader;
import drivers.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.LoginPage;
import utils.ReportBackupUtil;
import utils.WaitUtils;

public class BaseTest {

    @BeforeSuite
    public void backupReports() {
        ReportBackupUtil.backupPreviousResults();
    }

    @BeforeMethod
    public void setUp() {
        DriverManager.initializeDriver();

        WaitUtils.initialize();

        DriverManager.getDriver().get(
                ConfigReader.get("websiteUrl")
        );
    }

    protected void login(
            String username,
            String password,
            String expectedResult,
            String secretAnswer) {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        String result = loginPage.waitForSuccessfulLogin();

        if ("CONCURRENT".equals(result)) {

            loginPage.handleConcurrentLogin(secretAnswer);

            Assert.assertTrue(
                    loginPage.waitForHomePage(),
                    "Home page not displayed after concurrent login handling"
            );

        } else if ("HOME".equals(result)) {

            System.out.println(
                    "Login successful - Home page displayed."
            );

        } else {

            Assert.fail(
                    "Unexpected login result: " + result
            );
        }


// --------------------------------------------
// POST LOGIN POPUPS
// --------------------------------------------

        loginPage.dismissPasswordExpiryPopup();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}