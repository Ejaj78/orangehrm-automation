package tests.employeetest;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.employeepage.UpdateEmployeePage;
import utils.ConfigReader;


public class UpdateEmployeeTest extends BaseTest {

    @Test
    public void updateEmployeeNameTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        UpdateEmployeePage update = new UpdateEmployeePage(driver);

        boolean isEmpFound = update.searchEmployee(ConfigReader.get("employee.id"));

        if (isEmpFound) {
            update.updateFullName(ConfigReader.get("employee.firstname"), ConfigReader.get("employee.lastname"));
            if(update.isUpdateSuccessful()){
                System.out.println("Employee Updated successfully");
            }else System.out.println("Employee found but update failed");
        } else System.out.println("Update not done because Employee not found in system");
    }
}
