package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import utils.WindowManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import static javax.print.attribute.standard.ReferenceUriSchemesSupported.FILE;

// This class serves as a base test class that sets up the WebDriver and initializes the HomePage object before each test class,
// and quits the WebDriver after all tests are completed.
public class BaseTests {
    private WebDriver driver;
    protected HomePage homePage;
    // This method is annotated with @BeforeClass, which means it will be executed before any test methods in the class.
    // It initializes the WebDriver, navigates to the specified URL, and creates an instance of the HomePage class.
    @BeforeMethod
    public void setUp(){
        driver = new EdgeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        homePage = new HomePage(driver);

    }





    @AfterMethod
    public void recordFailure(ITestResult result){


        if (result.getStatus() == ITestResult.FAILURE){

            var camera = (TakesScreenshot) driver;
            File screenshot =
                    camera.getScreenshotAs(OutputType.FILE);

            try {

                File folder =
                        new File("resources/screenshots");

                folder.mkdirs();

                String fileName =
                        result.getName() + ".png";

                File destination =
                        new File(folder, fileName);

                Files.move(
                        screenshot.toPath(),
                        destination.toPath()
                );

                System.out.println(
                        "Screenshot saved at: "
                                + destination.getAbsolutePath()
                );

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }


    @AfterClass
    public void tearDown(){
        driver.quit();
    }



    public WindowManager getWindowManager(){
          return new WindowManager(driver);
    }


}
