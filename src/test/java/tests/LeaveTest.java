package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LeavePage;
import utils.ExcelUtils;

public class LeaveTest extends BaseTest {

    String excelPath = "src/test/resources/testdata/OrangeHRM_TestData.xlsx";
    String sheetName = "LeaveData";

    @DataProvider(name = "leaveData")
    public Object[][] getLeaveData() {
        ExcelUtils excel = new ExcelUtils(excelPath, sheetName);
        int rowCount = excel.getRowCount();
        int colCount = excel.getColumnCount();

        Object[][] data = new Object[rowCount - 1][colCount]; // excluding header

        for (int i = 1; i < rowCount; i++) { // skip header
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = excel.getCellData(i, j);
            }
        }
        excel.closeWorkbook();
        return data;
    }

    @Test(dataProvider = "leaveData")
    public void applyLeave(String employeeName, String leaveType, String fromDate,
                           String toDate, String comment, String status) {
        test = extent.createTest("Leave Test - Apply Leave for: " + employeeName);
        try {
            LeavePage leavePage = new LeavePage(driver);
            leavePage.openLeaveMenu();
            test.log(Status.INFO, "Opened Leave Menu");

            leavePage.applyLeave(employeeName, leaveType, fromDate);
            test.log(Status.INFO, "Applied leave for: " + employeeName);
            takeScreenshot("Leave_Apply_" + employeeName.replace(" ", "_"));

            test.log(Status.PASS, "Leave applied successfully for: " + employeeName);

        } catch (Exception e) {
            test.log(Status.FAIL, "Exception: " + e.getMessage());
            takeScreenshot("Leave_Exception_" + employeeName.replace(" ", "_"));
        }
    }
}

