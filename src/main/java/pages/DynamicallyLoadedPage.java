package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicallyLoadedPage {
    private WebDriver driver;
    public By exampleOneLink = By.linkText("Example 1: Element on page that is hidden");
    public DynamicallyLoadedPage(WebDriver driver){
        this.driver = driver;
    }

    public DynamicallyLoadedExampleOnePage clickExampleOne(){
        driver.findElement(exampleOneLink).click();
        return new DynamicallyLoadedExampleOnePage(driver);
    }

}
