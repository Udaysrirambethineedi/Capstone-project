package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.PIMPage;
import utils.ExcelUtils;

public class PIMTest extends BaseTest {

    String excelPath = "src/test/resources/testdata/OrangeHRM_TestData.xlsx";
    String sheetName = "PIMData";

    @DataProvider(name = "pimData")
    public Object[][] getPIMData() {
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

    @Test(dataProvider="pimData")
    public void addEmployee(String action, String firstName, String lastName, String empId,
                            String photo, String username, String password, String status) {
        test = extent.createTest("PIM Test - " + action + " Employee: " + firstName + " " + lastName);
        try {
            PIMPage pimPage = new PIMPage(driver);
            pimPage.openPIMMenu();
            test.log(Status.INFO, "Opened PIM Menu");

            if (action.equalsIgnoreCase("Add")) {
                pimPage.addEmployee(firstName, lastName, empId);
                test.log(Status.INFO, "Added Employee: " + firstName + " " + lastName);
                takeScreenshot("PIM_AddEmployee_" + firstName + lastName);
            } else if (action.equalsIgnoreCase("Delete")) {
                pimPage.deleteEmployee(empId);
                test.log(Status.INFO, "Deleted Employee: " + firstName + " " + lastName);
                takeScreenshot("PIM_DeleteEmployee_" + firstName + lastName);
            }

            test.log(Status.PASS, action + " action completed for Employee: " + firstName + " " + lastName);

        } catch (Exception e) {
            test.log(Status.FAIL, "Exception: " + e.getMessage());
            takeScreenshot("PIM_Exception_" + firstName + lastName);
        }
    }
}

