package pages.employeepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import utils.WaitUtils;

import java.time.Duration;

public class AddEmployeePage {

    WebDriver driver;
    WebDriverWait wait;

    private By pim = By.xpath("//span[text()='PIM']");
    private By addBtn = By.xpath("//a[text()='Add Employee']");
    private By firstName = By.name("firstName");
    private By lastName = By.name("lastName");
    private By saveBtn = By.xpath("//button[@type='submit']");
    By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");


    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean createEmployee(String fName, String lName) {

        WaitUtils.click(driver, pim);
        WaitUtils.click(driver, addBtn);

        WaitUtils.waitForLoaderToDisappear(driver);

        WaitUtils.sendKeys(driver, firstName, fName);
        WaitUtils.sendKeys(driver, lastName, lName);

        WaitUtils.waitForLoaderToDisappear(driver);
        WaitUtils.click(driver, saveBtn);

        WebElement ele = WaitUtils.waitForVisible(driver, personalDetailsHeader);
        boolean isAdded = ele.isDisplayed();
        if(isAdded) System.out.println("Employee Added Successfully");
        return isAdded;
    }
}
