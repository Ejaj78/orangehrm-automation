package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class DashboardPage {
    WebDriver driver;
    WebDriverWait wait;

    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private By profileMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private By logoutBtn = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("explicit.wait1")));
    }

    public boolean isDashboardVisible() {
        boolean isVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader))
                .isDisplayed();
        if (isVisible) System.out.println("Dashboard is Visible");
        return isVisible;
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
    }
}
