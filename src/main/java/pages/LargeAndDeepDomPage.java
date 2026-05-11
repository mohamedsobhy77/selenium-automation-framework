package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LargeAndDeepDomPage {
    private WebDriver driver;
    private By tableLokator = By.id("large-table");
    public LargeAndDeepDomPage(WebDriver driver){
        this.driver = driver;
    }

    public void scrollToTable(){
        WebElement tableElement = driver.findElement(tableLokator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String scrollScript = "arguments[0].scrollIntoView(true);";
        js.executeScript(scrollScript, tableElement);
    }

}
