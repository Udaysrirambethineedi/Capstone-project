package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PIMPage {

    WebDriver driver;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By pimMenu = By.id("menu_pim_viewPimModule");
    private By addEmployeeMenu = By.id("menu_pim_addEmployee");
    private By empFirstName = By.id("firstName");
    private By empMiddleName = By.id("middleName");
    private By empLastName = By.id("lastName");
    private By saveButton = By.id("btnSave");
    private By empIdField = By.id("empsearch_id");
    private By searchButton = By.id("searchBtn");
    private By deleteButton = By.xpath("//input[@id='ohrmList_chkSelectAll']");
    private By confirmDeleteButton = By.id("dialogDeleteBtn");

    // Open PIM Menu
    public void openPIMMenu() {
        driver.findElement(pimMenu).click();
    }

    // Add Employee
    public void addEmployee(String firstName, String middleName, String lastName) {
        driver.findElement(pimMenu).click();
        driver.findElement(addEmployeeMenu).click();
        driver.findElement(empFirstName).sendKeys(firstName);
        driver.findElement(empMiddleName).sendKeys(middleName);
        driver.findElement(empLastName).sendKeys(lastName);
        driver.findElement(saveButton).click();
    }

    // Search Employee by first name
    public void searchEmployee(String name) {
        driver.findElement(pimMenu).click();
        WebElement searchInput = driver.findElement(empIdField);
        searchInput.clear();
        searchInput.sendKeys(name);
        driver.findElement(searchButton).click();
    }

    // Delete Employee by first name
    public void deleteEmployee(String name) {
        searchEmployee(name); // First search
        driver.findElement(deleteButton).click(); // Select all checkboxes
        driver.findElement(confirmDeleteButton).click(); // Confirm delete
    }
}


