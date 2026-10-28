package org.example.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoqaForm {
    public static WebDriver driver;

    @FindBy(xpath = "//*[@id='firstName']")
    WebElement firstName;
    @FindBy(xpath = "//*[@id='lastName']")
    WebElement lastName;
    @FindBy(xpath = "//*[@id='userEmail']")
    WebElement userEmail;
    @FindBy(id= "userNumber")
    WebElement userNumber;
    @FindBy(css= "#dateOfBirthInput")
    WebElement dateOfBirthInput;

    public DemoqaForm(WebDriver driverParam){
        driver = driverParam;
        PageFactory.initElements(driverParam,this);
    }

    public void setUserNumber (String numberParam) {
        userNumber.clear();
        userNumber.sendKeys(numberParam);
    }

    public void setDate(String dateParam) {
        dateOfBirthInput.sendKeys(Keys.CONTROL, "a");
        dateOfBirthInput.sendKeys(dateParam);
        dateOfBirthInput.sendKeys(Keys.ENTER);
    }

    public void setLastName(String lastNameParam){
        lastName.clear();
        lastName.sendKeys(lastNameParam);
    }

    public void setFirstName(String firstNameParam){
        firstName.clear();
        firstName.sendKeys(firstNameParam);
    }
    public void setUserEmail(String userEmailParam){
        userEmail.clear();
        userEmail.sendKeys(userEmailParam);
    }
    public void setGender(String genderParam){
        WebElement gender = driver.findElement(By.xpath("//*[@id='genterWrapper']//label[text()='" + genderParam + "']"));
        gender.click();

    }
}
