package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecureAreaPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By successMessageLocator = By.id("flash");


    // Constructor that initializes the WebDriver instance
    public SecureAreaPage(WebDriver driver){
        this.driver = driver;
    }



    // This method returns the text of the success message displayed on the page after a successful login
    public String getSuccessMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait
                .until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator))
                .getText();
    }

}
