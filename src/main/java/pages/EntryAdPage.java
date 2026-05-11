package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntryAdPage {
    private WebDriver driver;
    private By closeButton = By .xpath("(//p[normalize-space()='Close'])[1]");
    private By title = By.xpath("(//h3[normalize-space()='Entry Ad'])[1]");
    private By clickHereLink = By.linkText("click here");
    public EntryAdPage ( WebDriver driver){
        this.driver = driver;
    }

    public void clickCloseButton(){
        driver.findElement(closeButton).click();
    }

    public String getTitle(){
        return driver.findElement(title).getText();
    }

    public void setClickHereLink(){
        driver.findElement(clickHereLink).click();
    }




}
