package FileUpload;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.HomePage;

import static org.testng.Assert.assertEquals;

public class FileUploadTests extends BaseTests {

    @Test
    public void testFileUpload(){
        String filename = "Test Case.xlsx";
        String FilePath = "D:\\Selenium_Route_Prctice\\resources\\"+filename;
        var fileUploadPage = homePage.clickFileUpload();
        fileUploadPage.uploadFile(FilePath);
        fileUploadPage.clickUploadButton();
        assertEquals(fileUploadPage.getUploadedFileName(),filename,"Uploaded file name should match the selected file name");


    }

}
