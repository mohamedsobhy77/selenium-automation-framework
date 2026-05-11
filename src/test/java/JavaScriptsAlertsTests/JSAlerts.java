package JavaScriptsAlertsTests;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class JSAlerts extends BaseTests {

    @Test
    public void testJSAlert() {
        var jsAlertsPage = homePage.clickJavaScriptAlerts();
        jsAlertsPage.clickJSAlertButton();
        jsAlertsPage.alert_accept();
        assertEquals(jsAlertsPage.getResultText(), "You successfully clicked an alert", "Result text is incorrect!");

    }

    @Test
    public void testJSConfirm(){
        var jsalertspage = homePage.clickJavaScriptAlerts();
        jsalertspage.clickJSConfirmButton();
        String text = jsalertspage.alert_getText();
        assertEquals(text, "I am a JS Confirm", "Alert text is incorrect!");
        jsalertspage.alert_dismiss();
    }

    @Test
    public void testJSPrompt(){
        String text = "Test";
        var jsalertpage = homePage.clickJavaScriptAlerts();
        jsalertpage.clickJSPromptButton();
        jsalertpage.alert_sendKeys(text);
        jsalertpage.alert_accept();
        assertEquals(jsalertpage.getResultText(), "You entered: "+ text,   "Result text is incorrect!");
    }
}

