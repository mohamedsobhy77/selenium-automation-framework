package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicallyLoadedExampleOnePage {
    private WebDriver driver;
    public By SatrtButton = By.cssSelector("#start button");
    public By HelloWorldText = By.cssSelector("#finish h4");
    public By loadingBar = By.id("loading");
    public DynamicallyLoadedExampleOnePage(WebDriver driver){
        this.driver = driver;
    }


        public void clickStartButton(){
            driver.findElement(SatrtButton).click();
            // wait for the loading bar to disappear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.invisibilityOf(driver.findElement(loadingBar)));

        }

        public String getHelloWorldText(){
            return driver.findElement(HelloWorldText).getText();
        }

}
