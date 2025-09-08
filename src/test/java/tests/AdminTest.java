package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AdminPage;
import utils.ExcelUtils;

public class AdminTest extends BaseTest {

    String excelPath = "src/test/resources/testdata/OrangeHRM_TestData.xlsx";
    String sheetName = "AdminData";

    @DataProvider(name = "adminData")
    public Object[][] getAdminData() {
        ExcelUtils excel = new ExcelUtils(excelPath, sheetName);
        int rowCount = excel.getRowCount();
        int colCount = excel.getColumnCount();

        Object[][] data = new Object[rowCount - 1][colCount]; // excluding header

        for (int i = 1; i < rowCount; i++) { // skip header row
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = excel.getCellData(i, j);
            }
        }
        excel.closeWorkbook();
        return data;
    }

    @Test(dataProvider = "adminData")
    public void manageUser(String userRole, String employeeName, String username,
                           String status, String password, String action) {

        test = extent.createTest("Admin Test - " + action + " User: " + username);
        try {
            AdminPage adminPage = new AdminPage(driver);
            adminPage.openAdminMenu();
            test.log(Status.INFO, "Opened Admin Menu");

            if (action.equalsIgnoreCase("Add")) {
                adminPage.addUser(userRole, employeeName);
                test.log(Status.INFO, "Added User: " + username);
                takeScreenshot("Admin_AddUser_" + username);
            } else if (action.equalsIgnoreCase("Delete")) {
                adminPage.deleteUser(username);
                test.log(Status.INFO, "Deleted User: " + username);
                takeScreenshot("Admin_DeleteUser_" + username);
            }

            test.log(Status.PASS, action + " action completed for user: " + username);

        } catch (Exception e) {
            test.log(Status.FAIL, "Exception: " + e.getMessage());
            takeScreenshot("Admin_Exception_" + username);
        }
    }
}


