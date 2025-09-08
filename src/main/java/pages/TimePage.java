package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TimePage {

    WebDriver driver;

    // Constructor
    public TimePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By menuTime = By.id("menu_time_viewTimeModule"); // Main Time menu
    private By menuTimesheets = By.id("menu_time_Timesheets"); // Timesheets submenu
    private By employeeNameField = By.id("employee"); // Employee Name input field
    private By viewButton = By.id("btnView"); // View button
    private By submitButton = By.id("btnSubmit"); // Submit button in timesheet
    private By approveButton = By.id("btnApprove"); // Approve button in timesheet

    // Method to open Time menu
    public void openTimeMenu() throws InterruptedException {
        WebElement timeMenu = driver.findElement(menuTime);
        timeMenu.click();
        Thread.sleep(1000); // small wait for menu to load
    }

    // Method to view a timesheet for a specific employee
    public void viewTimesheet(String employeeName) throws InterruptedException {
        driver.findElement(menuTimesheets).click();
        Thread.sleep(1000);
        WebElement employeeInput = driver.findElement(employeeNameField);
        employeeInput.clear();
        employeeInput.sendKeys(employeeName);
        driver.findElement(viewButton).click();
        Thread.sleep(2000); // wait for timesheet to display
    }

    // Method to submit a timesheet
    public void submitTimesheet(String employeeName) throws InterruptedException {
        viewTimesheet(employeeName);
        driver.findElement(submitButton).click();
        Thread.sleep(2000); // wait for submission confirmation
    }

    // Method to approve a timesheet
    public void approveTimesheet(String employeeName) throws InterruptedException {
        viewTimesheet(employeeName);
        driver.findElement(approveButton).click();
        Thread.sleep(2000); // wait for approval confirmation
    }

	public void addTimeEntry(String employeeName, String projectName, String startTime, String endTime,
			String hoursWorked, String comments) {
		// TODO Auto-generated method stub
		
	}

	
}

