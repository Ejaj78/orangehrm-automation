package pages.employeepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;
import utils.WaitUtils;

import java.time.Duration;

public class DeleteEmployeePage {

    WebDriver driver;
    WebDriverWait wait;

    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By empIdField = By.xpath("//label[text()='Employee Id']/../following-sibling::div/input");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By noRecordsFound = By.xpath("//span[text()='No Records Found']");
    private By confirmDelete = By.xpath("//button[text()=' Yes, Delete ']");

    public DeleteEmployeePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean searchEmployee(String id) {

        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        WaitUtils.waitForLoaderToDisappear(driver);

        wait.until(ExpectedConditions.visibilityOfElementLocated(empIdField)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(empIdField)).sendKeys(id);

        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
        WaitUtils.waitForLoaderToDisappear(driver);

        By searchedRow = By.xpath("//div[@class='oxd-table-body']//div[text()='" + id + "']");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchedRow));
            return true;   // employee found
        } catch (Exception e) {

            if (driver.findElements(noRecordsFound).size() > 0) {
                System.out.println("No Records Found for ID: " + id);
            }

            return false;  // employee not found
        }
    }


    public void deleteEmployee(String id) {

        boolean isFound = searchEmployee(id);

        if (!isFound) {
            System.out.println("Delete skipped. Employee not present.");
            return;
        }

        By deleteBtn = By.xpath(
                "//div[@class='oxd-table-body']//div[text()='" + id + "']" +
                        "/ancestor::div[contains(@class,'oxd-table-card')]" +
                        "//button[contains(@class,'oxd-icon-button')][2]");

        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmDelete)).click();
        WaitUtils.waitForLoaderToDisappear(driver);

        System.out.println("Employee id: " + id + " deleted successfully");
    }

}
