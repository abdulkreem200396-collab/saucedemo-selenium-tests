package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    // LOGIN-01: valid credentials open the products page
    @Test
    public void validLoginOpensProductsPage() {
        loginPage.login("standard_user", "secret_sauce");
        loginPage.waitForProductsPage();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    // LOGIN-05: valid username, wrong password shows an error
    @Test
    public void wrongPasswordShowsError() {
        loginPage.login("standard_user", "wrong123");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }
 // LOGIN-02: both fields empty
    @Test
    public void emptyFieldsShowUsernameRequiredError() {
        loginPage.login("", "");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username is required");
    }

    // LOGIN-07: locked-out user
    @Test
    public void lockedOutUserShowsError() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}