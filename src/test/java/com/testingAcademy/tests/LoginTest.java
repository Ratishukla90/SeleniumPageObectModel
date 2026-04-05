package com.testingAcademy.tests;
import com.testingAcademy.base.BaseTest;
import com.testingAcademy.pages.DashboardPage;
import com.testingAcademy.pages.FreeTrialPage;
import com.testingAcademy.pages.LoginPage;
import com.testingAcademy.utils.ConfigReader;
import com.testingAcademy.utils.WaitUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void negativeTest() {

        // Read values from config.properties
        String name = ConfigReader.get("invalid_name");
        String email = ConfigReader.get("invalid_email");
        String password = ConfigReader.get("invalid_password");

        LoginPage login = new LoginPage(driver);
        login.login(name, password);

        String actual = login.getErrorMessage(); // already handled wait
        Assert.assertTrue(actual.contains("did not match"));
    }

    @Test
    public void positiveTest() {
        // Read values from config.properties
        String name = ConfigReader.get("valid_name");
        String email = ConfigReader.get("valid_email");
        String password = ConfigReader.get("valid_password");

        LoginPage login = new LoginPage(driver);
        login.login(email, password);
        DashboardPage dp = new DashboardPage(driver);
        Assert.assertTrue(dp.isDashboardVisible());
        // Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
        @Test
        public void verifyFreeTrial() {
            FreeTrialPage ftp = new FreeTrialPage(driver);
            ftp.clickFreeTrial();
            ftp.switchToNewTab();

            // Read values from config.properties
            String name = ConfigReader.get("valid_name");
            String email = ConfigReader.get("valid_email");
            String password = ConfigReader.get("valid_password");

            ftp.fillForm(name,email,password);
            ftp.submit();
        }

    }

