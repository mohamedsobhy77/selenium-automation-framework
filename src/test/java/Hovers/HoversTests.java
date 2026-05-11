package Hovers;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.*;


public class HoversTests extends BaseTests {
    @Test
    public void testHovers(){
        var hoversPage = homePage.clickHovers();
        var figureCaption = hoversPage.hoverOverFigure(1);
        assertTrue(figureCaption.isCaptionDisplayed(), "Caption is not displayed");
        assertEquals(figureCaption.getname(), "name: user1", "Caption name is incorrect");
        assertEquals(figureCaption.getLink(), "View profile", "Caption link text is incorrect");
        assertTrue(figureCaption.getLinkURL().endsWith("/users/1"),  "Caption link URL is incorrect");
    }
}
