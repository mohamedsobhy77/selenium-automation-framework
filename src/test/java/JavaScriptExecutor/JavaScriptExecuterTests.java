package JavaScriptExecutor;

import base.BaseTests;
import org.testng.annotations.Test;

public class JavaScriptExecuterTests extends BaseTests {

    @Test
    public void scrollToTableTest(){
        var LargeAndDeepDomPage = homePage.clickLargeAndDeepDom();
        LargeAndDeepDomPage.scrollToTable();

    }

    @Test
    public void scrollToParagraphTest(){
        var infiniteScrollPage = homePage.clickInfiniteScroll();
        infiniteScrollPage.scrollToParagraph(5);
    }

}
