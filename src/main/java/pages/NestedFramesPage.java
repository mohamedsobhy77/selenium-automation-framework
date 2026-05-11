package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage {
    private WebDriver driver;
    private String parentFrame = "frame-top";
    private String leftFrame = "frame-left";
    private String middleFrame = "frame-middle";
    private String rightFrame = "frame-right";
    private String bottomFrame = "frame-bottom";
    private By body = By.tagName("body");
    public NestedFramesPage(WebDriver driver){
        this.driver = driver;
    }

    public String getLeftFrame(){
        driver.switchTo().frame(parentFrame);
        driver.switchTo().frame(leftFrame);
        String LeftText = driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return LeftText;
    }

    public String getMiddleFrame(){
        driver.switchTo().frame(parentFrame);
        driver.switchTo().frame(middleFrame);
        String MiddleText = driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return MiddleText;
    }

    public String getRightFrame(){
        driver.switchTo().frame(parentFrame);
        driver.switchTo().frame(rightFrame);
        String RightText = driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return RightText;
    }

    public String getBottomFrame(){
       driver.switchTo().frame(bottomFrame);
        String BottomText = driver.findElement(body).getText();
       driver.switchTo().defaultContent();
        return BottomText;
    }


}
