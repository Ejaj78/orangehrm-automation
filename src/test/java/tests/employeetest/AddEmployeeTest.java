package tests.employeetest;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.employeepage.AddEmployeePage;
import utils.ConfigReader;

public class AddEmployeeTest extends BaseTest {

    @Test
    public void addEmployeeTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        AddEmployeePage emp = new AddEmployeePage(driver);
        emp.createEmployee(ConfigReader.get("employee.firstname"), ConfigReader.get("employee.lastname"));
    }
}

