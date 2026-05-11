package Navigation;

import base.BaseTests;
import org.testng.annotations.Test;
import utils.WindowManager;

import static org.testng.Assert.assertEquals;

public class NavigateTests extends BaseTests {
    @Test
    public void testNavigation(){
        homePage.clickDynamicallyLoaded().clickExampleOne();
        getWindowManager().goBack();
        getWindowManager().refresh();
        getWindowManager().goForward();
        getWindowManager().goToUrl("https://www.google.com/");

    }

    @Test
    public void testSwitchToTab(){
      var newWindowPage  =  homePage.clickMultipleWindows().clickHere();
      getWindowManager().switchToTab("New Window");
      assertEquals(newWindowPage.getText(),"New Window", "You are in wrong tab");
    }
}
