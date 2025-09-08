package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminPage {

    WebDriver driver;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By menuAdmin = By.id("menu_admin_viewAdminModule");
    private By userManagement = By.id("menu_admin_UserManagement");
    private By users = By.id("menu_admin_viewSystemUsers");
    private By addButton = By.id("btnAdd");
    private By usernameField = By.id("systemUser_userName");
    private By passwordField = By.id("systemUser_password");
    private By saveButton = By.id("btnSave");
    private By searchUsernameField = By.id("searchSystemUser_userName");
    private By searchButton = By.id("searchBtn");
    private By deleteButton = By.id("btnDelete");
    private By confirmDeleteButton = By.id("dialogDeleteBtn");

    // Navigate Admin > Users
    public void openUserManagement() throws InterruptedException {
        driver.findElement(menuAdmin).click();
        Thread.sleep(500);
        driver.findElement(userManagement).click();
        Thread.sleep(500);
        driver.findElement(users).click();
        Thread.sleep(1000);
    }

    // Add a new user
    public void addUser(String username, String password) throws InterruptedException {
        openUserManagement();
        driver.findElement(addButton).click();
        Thread.sleep(500);
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(saveButton).click();
        Thread.sleep(1000);
    }

    // Search for a user
    public void searchUser(String username) throws InterruptedException {
        openUserManagement();
        WebElement searchField = driver.findElement(searchUsernameField);
        searchField.clear();
        searchField.sendKeys(username);
        driver.findElement(searchButton).click();
        Thread.sleep(1000);
    }

    // Delete a user
    public void deleteUser(String username) throws InterruptedException {
        searchUser(username);
        driver.findElement(deleteButton).click();
        Thread.sleep(500);
        driver.findElement(confirmDeleteButton).click();
        Thread.sleep(1000);
    }

	public void openAdminMenu() {
		// TODO Auto-generated method stub
		
	}
}

