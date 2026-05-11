package Modals;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ModalsTests extends BaseTests {

    @Test
    public void testEntryAd(){
        var entryAdPage = homePage.clickEntryAd();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        entryAdPage.clickCloseButton();
        entryAdPage.setClickHereLink();
        assertEquals(entryAdPage.getTitle(), "Entry Ad", "Entry Ad title is incorrect");
    }
}
