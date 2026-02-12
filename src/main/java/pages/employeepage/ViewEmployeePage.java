package pages.employeepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class ViewEmployeePage {

    WebDriver driver;

    // ---------- locators ----------
    By pimMenu = By.xpath("//span[text()='PIM']");
    By employeeList = By.xpath("//a[text()='Employee List']");
    By searchBtn = By.xpath("//button[@type='submit']");

    By searchNameInput = By.xpath("//input[@placeholder='Type for hints...']");
    By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']");
    By noRecordsText = By.xpath("//span[text()='No Records Found']");
    By employeeIdCell = By.xpath(".//div[contains(@class,'oxd-table-cell')][2]");


    // ---------- constructor ----------
    public ViewEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    // ---------- view employee ----------
    public String getEmployeeIdByFirstName(String empName) {

        WaitUtils.waitForLoaderToDisappear(driver);
        WaitUtils.click(driver, pimMenu);
        WaitUtils.click(driver, employeeList);

        WaitUtils.clearAndType(driver, searchNameInput, empName);
        WaitUtils.click(driver, searchBtn);

        WaitUtils.waitForLoaderToDisappear(driver);


        WaitUtils.waitForAnyOf(driver, tableRows, noRecordsText);


        if (WaitUtils.isDisplayed(driver, noRecordsText)) {
            System.out.println("Employee not found for name: " + empName);
            return null;
        }


        List<WebElement> rows = driver.findElements(tableRows);
        WebElement firstRow = rows.get(0);

        String empId = firstRow.findElement(employeeIdCell).getText();
        System.out.println("Employee ID for " + empName + " is: " + empId);

        return empId;
    }
}
