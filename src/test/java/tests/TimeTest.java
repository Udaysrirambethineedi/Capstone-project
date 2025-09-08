package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.TimePage;
import utils.ExcelUtils;

public class TimeTest extends BaseTest {

    String excelPath = "src/test/resources/testdata/OrangeHRM_TestData.xlsx";
    String sheetName = "TimeData";

    @DataProvider(name = "timeData")
    public Object[][] getTimeData() {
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

    @Test(dataProvider = "timeData")
    public void addTimeEntry(String employeeName, String projectName, String startTime,
                             String endTime, String hoursWorked, String comments) {
        test = extent.createTest("Time Test - Add Time Entry for: " + employeeName);
        try {
            TimePage timePage = new TimePage(driver);
            timePage.openTimeMenu();
            test.log(Status.INFO, "Opened Time Menu");

            timePage.addTimeEntry(employeeName, projectName, startTime, endTime, hoursWorked, comments);
            test.log(Status.INFO, "Added time entry for: " + employeeName);
            takeScreenshot("Time_Add_" + employeeName.replace(" ", "_"));

            test.log(Status.PASS, "Time entry added successfully for: " + employeeName);

        } catch (Exception e) {
            test.log(Status.FAIL, "Exception: " + e.getMessage());
            takeScreenshot("Time_Exception_" + employeeName.replace(" ", "_"));
        }
    }
}


