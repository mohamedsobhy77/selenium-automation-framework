package utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class WindowManager {
    private WebDriver driver;
    private WebDriver.Navigation navigate;
    public WindowManager(WebDriver driver) {
        this.driver = driver;
        this.navigate = driver.navigate();

    }
    public void goBack() {
        navigate.back();
    }

    public void goForward() {
        navigate.forward();
    }

    public void refresh() {
        navigate.refresh();
    }

    public void goToUrl(String url) {
        navigate.to(url);
    }

    public void switchToTab(String title){
        Set<String> windowHandels = driver.getWindowHandles();
        System.out.println("No of Tabs" + windowHandels.size());
        for (String windowhandel:windowHandels){
            System.out.println(windowhandel);
        }
        for(String windowhandel:windowHandels){
            driver.switchTo().window(windowhandel);
            if(title.equals(driver.getTitle())){
                break;
            }
        }

    }

}
