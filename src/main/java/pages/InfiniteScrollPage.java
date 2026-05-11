package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class InfiniteScrollPage {
    private WebDriver driver;
    private By paragraphLocator = By.className("jscroll-added");
    public InfiniteScrollPage(WebDriver driver) {
        this.driver = driver;
    }

    public void scrollToParagraph(int paragraphNumber) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String script = "window.scrollTo(0, document.body.scrollHeight);";
        while (getParagraphCount() < paragraphNumber) {
            js.executeScript(script);
        }
    }

    private int getParagraphCount() {
        return driver.findElements(paragraphLocator).size();
    }


}
