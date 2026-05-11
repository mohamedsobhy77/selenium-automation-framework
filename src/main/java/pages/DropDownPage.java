package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class DropDownPage {
    private WebDriver driver;
    private By dropDownMenu = By.id("dropdown");

    public DropDownPage(WebDriver driver){
        this.driver = driver;
    }

    // select option from dropdown
    // This method takes a string parameter "option" and uses the Select class to select an option from the dropdown menu based on the visible text that contains the provided option.

    public void selectFromDown(String option){

        findDropDownElement().selectByVisibleText(option);
    }

    // get selected option from dropdown
    // This method retrieves all the selected options from the dropdown menu, extracts their visible text,
    // and returns a list of strings representing the selected options.
    // It uses the Select class to find the dropdown element and then iterates through the selected options to collect their text into a list.
    // The method returns a list of strings containing the visible text of all selected options in the dropdown menu.


    public List<String> getSelectedOption(){
        List<WebElement> optionsElemnts = findDropDownElement().getAllSelectedOptions();
        List<String> optionsText = new ArrayList<>();
        for(WebElement element : optionsElemnts){
            optionsText.add(element.getText());
        }
        return optionsText;

    }

    private Select findDropDownElement(){
        return new Select(driver.findElement(dropDownMenu));
    }














}
