package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {

    String excelPath = "src/test/resources/testdata/OrangeHRM_TestData.xlsx";
    String sheetName = "LoginData";

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        ExcelUtils excel = new ExcelUtils(excelPath, sheetName);
        int rowCount = excel.getRowCount();
        int colCount = excel.getColumnCount();

        Object[][] data = new Object[rowCount - 1][colCount]; // excluding header row

        for (int i = 1; i < rowCount; i++) { // start from 1 to skip header
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = excel.getCellData(i, j);
            }
        }
        excel.closeWorkbook();
        return data;
    }

    @Test(priority = 1, dataProvider = "loginData")
    public void loginTests(String username, String password, String expectedResult) {
        test = extent.createTest("Login Test - Username: " + username + " | Password: " + password);

        try {
            LoginPage loginPage = new LoginPage(driver);

            loginPage.enterUsername(username);
            test.log(Status.INFO, "Entered Username: " + username);

            loginPage.enterPassword(password);
            test.log(Status.INFO, "Entered Password: " + password);

            loginPage.clickLogin();
            test.log(Status.INFO, "Clicked Login Button");

            // Verification
            boolean loginSuccess = driver.getCurrentUrl().contains("dashboard");
            if (expectedResult.equalsIgnoreCase("Success") && loginSuccess) {
                test.log(Status.PASS, "User successfully logged in");
                takeScreenshot("Login_Success_" + username);
            } else if (expectedResult.equalsIgnoreCase("Fail") && !loginSuccess) {
                test.log(Status.PASS, "Proper error displayed for invalid login");
                takeScreenshot("Login_Fail_" + username);
            } else {
                test.log(Status.FAIL, "Test failed for username: " + username);
                takeScreenshot("Login_Error_" + username);
            }

        } catch (Exception e) {
            test.log(Status.FAIL, "Exception: " + e.getMessage());
            takeScreenshot("Login_Exception_" + username);
        }
    }
}



