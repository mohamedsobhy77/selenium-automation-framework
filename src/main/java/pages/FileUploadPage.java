package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FileUploadPage {
    private WebDriver driver;
    private By fileInput = By.id("file-upload");
    private By uploadButton = By.id("file-submit");
    private By uploadedFiles = By.id("uploaded-files");
    public FileUploadPage(WebDriver driver){
        this.driver = driver;
     }

     public void uploadFile(String FilePath){
        driver.findElement(fileInput).sendKeys(FilePath);
     }

     public void clickUploadButton(){
        driver.findElement(uploadButton).click();
     }

     public String getUploadedFileName(){
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         return wait
                 .until(ExpectedConditions.visibilityOfElementLocated(uploadedFiles))
                 .getText();
     }

}




