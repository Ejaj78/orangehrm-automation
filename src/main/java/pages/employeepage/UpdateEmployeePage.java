package pages.employeepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class UpdateEmployeePage {

    WebDriver driver;

    By pimMenu = By.xpath("//span[text()='PIM']");
    By searchId = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/input");
    By searchBtn = By.xpath("//button[@type='submit']");
    By employeeRowEditIcon = By.xpath("//div[@class='oxd-table-card']//i[contains(@class,'bi-pencil-fill')]");
    By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']");
    By noRecordsText = By.xpath("//span[text()='No Records Found']");
    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By saveBtn = By.xpath("(//button[@type='submit'])[1]");
    By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");
    By savedSuccessfullyIcon = By.xpath("//div[@id='oxd-toaster_1']");

    public UpdateEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean searchEmployee(String empId) {

        WaitUtils.click(driver, pimMenu);
        WaitUtils.clearAndType(driver, searchId, empId);
        WaitUtils.click(driver, searchBtn);

        WaitUtils.waitForAnyOf(driver, tableRows, noRecordsText);


        if (WaitUtils.isDisplayed(driver, noRecordsText)) {

            System.out.println("Employee not found");
            return false;
        }

        WaitUtils.click(driver, employeeRowEditIcon);
        WaitUtils.waitForVisible(driver, personalDetailsHeader);

        System.out.println("Employee found and opened");
        return true;
    }

    public void updateFirstName(String fName) {
        WaitUtils.sendKeys(driver, firstName, fName);
        save();
    }

    public void updateLastName(String lName) {
        WaitUtils.sendKeys(driver, lastName, lName);
        save();
    }

    public void updateFullName(String fName, String lName) {
        WaitUtils.waitForLoaderToDisappear(driver);
        WaitUtils.sendKeys(driver, firstName, fName);
        WaitUtils.sendKeys(driver, lastName, lName);
        save();
    }


    private void save() {
        WaitUtils.waitForLoaderToDisappear(driver);
        WaitUtils.click(driver, saveBtn);
        WaitUtils.waitForLoaderToDisappear(driver);
    }


    public boolean isUpdateSuccessful() {
        boolean isVisibleSavedIcon = WaitUtils.isDisplayed(driver, savedSuccessfullyIcon);
        if (isVisibleSavedIcon) return true;
        return isVisibleSavedIcon;
    }
}
