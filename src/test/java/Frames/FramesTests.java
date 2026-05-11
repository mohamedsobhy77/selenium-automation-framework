package Frames;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FramesTests extends BaseTests {
    @Test
    public void testNestedFrames(){
        var nestedFramesPage = homePage.clickFrames().clickNestedFrames();

        assertEquals(nestedFramesPage.getLeftFrame(), "LEFT", "Left frame text is incorrect");
        assertEquals(nestedFramesPage.getMiddleFrame(), "MIDDLE", "Middle frame text is incorrect");
        assertEquals(nestedFramesPage.getRightFrame(), "RIGHT", "Right frame text is incorrect");
        assertEquals(nestedFramesPage.getBottomFrame(), "BOTTOM", "Bottom frame text is incorrect");
    }

}
