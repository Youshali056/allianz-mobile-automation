package tests;

import listeners.ExtentTestManagerListener;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelUtility;

@Listeners(ExtentTestManagerListener.class)
public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return ExcelUtility.getExcelData(
                "src/test/resources/testdata/testdata.xlsx",
                "loginData"
        );
    }

    @Test(dataProvider = "loginData")
    public void loginScenarios(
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

        }  else if ("HOME".equals(result)) {


    } else {

        Assert.fail("Unexpected login result: " + result);
    }
    }
}