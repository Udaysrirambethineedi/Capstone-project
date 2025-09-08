package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class LeavePage {

    WebDriver driver;

    public LeavePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By leaveMenu = By.id("menu_leave_viewLeaveModule");
    private By applyMenu = By.id("menu_leave_applyLeave");
    private By leaveListMenu = By.id("menu_leave_viewLeaveList");
    private By leaveTypeDropdown = By.id("applyleave_txtLeaveType");
    private By fromDateField = By.id("applyleave_txtFromDate");
    private By toDateField = By.id("applyleave_txtToDate");
    private By commentField = By.id("applyleave_txtComment");
    private By applyButton = By.id("applyBtn");
    private By approveButton = By.id("btnApprove"); // Example, adjust based on actual page
    private By employeeField = By.id("leaveList_txtEmployee_empName");

    // Open Leave main menu
    public void openLeaveMenu() {
        driver.findElement(leaveMenu).click();
    }

    // Apply leave
    public void applyLeave(String fromDate, String toDate, String leaveType) {
        driver.findElement(leaveMenu).click();
        driver.findElement(applyMenu).click();

        Select leaveSelect = new Select(driver.findElement(leaveTypeDropdown));
        leaveSelect.selectByVisibleText(leaveType);

        driver.findElement(fromDateField).clear();
        driver.findElement(fromDateField).sendKeys(fromDate);

        driver.findElement(toDateField).clear();
        driver.findElement(toDateField).sendKeys(toDate);

        driver.findElement(commentField).sendKeys("Automated leave request");
        driver.findElement(applyButton).click();
    }

    // View leave list
    public void viewLeaveList(String fromDate, String toDate) {
        driver.findElement(leaveMenu).click();
        driver.findElement(leaveListMenu).click();

        driver.findElement(By.id("calFromDate")).clear();
        driver.findElement(By.id("calFromDate")).sendKeys(fromDate);

        driver.findElement(By.id("calToDate")).clear();
        driver.findElement(By.id("calToDate")).sendKeys(toDate);

        driver.findElement(By.id("btnSearch")).click();
    }

    // Approve leave
    public void approveLeave(String employeeName) {
        driver.findElement(leaveMenu).click();
        driver.findElement(leaveListMenu).click();

        driver.findElement(employeeField).clear();
        driver.findElement(employeeField).sendKeys(employeeName);

        driver.findElement(By.id("btnSearch")).click();
        driver.findElement(approveButton).click();
    }
}


