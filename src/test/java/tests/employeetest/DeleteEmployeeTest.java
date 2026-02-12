package tests.employeetest;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.employeepage.DeleteEmployeePage;
import utils.ConfigReader;

public class DeleteEmployeeTest extends BaseTest {

    @Test
    public void deleteEmployeeTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        DeleteEmployeePage emp = new DeleteEmployeePage(driver);

        emp.deleteEmployee(ConfigReader.get("employee.id"));
    }
}
