package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage {
    private WebDriver driver;
    private By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private By resultText = By.id("result");
    public JavaScriptAlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickJSAlertButton() {
        driver.findElement(jsAlertButton).click();
    }

    public void clickJSConfirmButton() {
        driver.findElement(jsConfirmButton).click();
    }

    public void clickJSPromptButton() {
        driver.findElement(jsPromptButton).click();
    }

    public void alert_accept(){
        driver.switchTo().alert().accept();
    }

    public void alert_dismiss(){
        driver.switchTo().alert().dismiss();
    }

    public String alert_getText(){
        return driver.switchTo().alert().getText();
    }


    public void alert_sendKeys(String text){
        driver.switchTo().alert().sendKeys(text);
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }




}
