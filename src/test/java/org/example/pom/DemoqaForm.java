package org.example.pom;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoqaForm {
    public static WebDriver driver;
    public static JavascriptExecutor js;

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
    @FindBy(id = "subjectsInput")
    WebElement subjectsInput;
    @FindBy(id = "state")
    WebElement state;
    @FindBy(id = "city")
    WebElement city;
    @FindBy(id= "submit")
    WebElement submit;
    public static void closeAdvert() {
        try {
            js.executeScript("var elem = document.evaluate(\"//*[@id='Ad.Plus-970x250-2']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;" +
                    "elem.parentNode.removeChild(elem);");
        }
        catch (Exception ignored) {}
        try {
            js.executeScript("var elem = document.evaluate(\"//footer\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;" +
                    "elem.parentNode.removeChild(elem);");
        } catch (Exception ignored) {}
    }
    public void setHobby(String hobbyParam){
        WebElement hobby = driver.findElement(By.xpath("//*[@id='hobbiesWrapper']//*[text()='" + hobbyParam + "']/../input"));
        hobby.sendKeys(" ");
    }
    public void setState(String stateParam){
        closeAdvert();
        scrollToEl(state);
        state.click();
        WebElement el = driver.findElement(By.xpath("//*[text()='" + stateParam + "']"));
        el.click();
    }
    public void setCity(String cityParam){
        city.click();
        WebElement el = driver.findElement(By.xpath("//*[text()='" + cityParam + "']"));
        el.click();
    }

    public void scrollToEl(WebElement el){
        new Actions(driver).scrollByAmount(0, 300).perform();
    }


    public DemoqaForm(WebDriver driverParam){

        driver = driverParam;
        js = (JavascriptExecutor) driverParam;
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
    public void setSubject (String subjectParam) {
            subjectsInput.sendKeys(subjectParam);
            subjectsInput.sendKeys(Keys.ENTER);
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
    public void submit(){
        submit.click();
    }
}
