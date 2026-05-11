package Keys;

import base.BaseTests;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import pages.KeyPressesPage;

import static org.testng.Assert.*;

public class KeysTests extends BaseTests {
    @Test
    public void testKeyPresses(){
        var keyPressesPage  = homePage.clickKeyPresses();
        keyPressesPage.setText("A" + Keys.SPACE);
        assertEquals(keyPressesPage.getResultText(), "You entered: SPACE", "Result text is incorrect");
    }
}
