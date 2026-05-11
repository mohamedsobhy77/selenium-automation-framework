package Wait;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.DynamicallyLoadedExampleOnePage;
import pages.DynamicallyLoadedPage;
import pages.HomePage;

import static org.testng.Assert.assertEquals;

public class WaitTests extends BaseTests {

    @Test
    public void testWait(){
        var dynamicallyLoadedExampleOnePage  = homePage.clickDynamicallyLoaded().clickExampleOne();
        dynamicallyLoadedExampleOnePage.clickStartButton();
        assertEquals(dynamicallyLoadedExampleOnePage.getHelloWorldText(), "Hello World!", "Hello World text is incorrect");

    }
}
