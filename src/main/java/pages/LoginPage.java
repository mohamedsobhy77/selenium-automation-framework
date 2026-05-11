package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.cssSelector("button[type='submit']");
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    // This method sets the username in the username input field
    public void setUsername(String username ){
        driver.findElement(usernameLocator).sendKeys(username);
    }

    // This method sets the password in the password input field
    public void setPassword(String password){
        driver.findElement(passwordLocator).sendKeys(password);
    }

    // This method clicks the login button and returns a new instance of the SecureAreaPage class
    public SecureAreaPage clickLoginButton(){
        driver.findElement(loginButtonLocator).click();
        return new SecureAreaPage(driver);
    }




}
