package org.example.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SubmitForm {
    public static WebDriver driver;
    public SubmitForm(WebDriver driverParam){
        driver = driverParam;
    }

    public String getStudentName(){
        return getValue("Student Name");
    }
    public String getStudentEmail(){
        return getValue("Student Email");
    }
    public String getGender(){
        return getValue("Gender");
    }
    public String getMobile(){
        return getValue("Mobile");
    }
    public String getValue(String labelParam){
        WebElement td = driver.findElement(By.xpath("//table//tr//td[text()='"+ labelParam +"']/../td[2]"));
        return td.getText();
    }
}
