package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        String currentUrl = driver.getCurrentUrl();
        boolean checkUrl = currentUrl.contains("dashboard");
        if (checkUrl) System.out.println("Login Successfully!");
        Assert.assertTrue(checkUrl, "Login failed, thats why dashboard not loaded");

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(dashboardPage.isDashboardVisible(), "Dashboard not visible, login failed");

        dashboardPage.logout();

    }
}
