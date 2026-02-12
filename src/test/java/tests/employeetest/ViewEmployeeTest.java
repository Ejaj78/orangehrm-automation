package tests.employeetest;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.employeepage.ViewEmployeePage;
import utils.ConfigReader;

public class ViewEmployeeTest extends BaseTest {

    @Test
    public void viewEmployeeTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        ViewEmployeePage view = new ViewEmployeePage(driver);
        String empId = view.getEmployeeIdByFirstName(ConfigReader.get("employee.firstname"));

        if (empId != null) {
            System.out.println("Employee ID: " + empId);
            System.out.println("Employee View Successfully");
        } else {
            System.out.println("Employee not found");
        }

    }
}
