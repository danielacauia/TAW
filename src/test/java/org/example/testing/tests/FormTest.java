package org.example.testng.tests;

import org.example.pom.DemoqaForm;
import org.example.utils.SeleniumDriver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FormTest {
    public static WebDriver driver;
    public static String URI = "https://demoqa.com/automation-practice-form";
    public static String FIRST_NAME = "Daniela";
    public static String LAST_NAME = "Cauia";
    public static String USER_EMAIL = "danielacauiaw2312@gmail.com";
    public static String USER_GENDER = "Female";
    public static String USER_NUMBER = "060739860";
    public static String DATE = "3 May 2007";

    @BeforeTest
    public void beforeTest(){
        driver = SeleniumDriver.getAutoLocalDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void formTest(){
        System.out.println("Start Test");
        driver.get(URI);
        DemoqaForm form = new DemoqaForm(driver);
        form.setFirstName(FIRST_NAME);
        form.setLastName(LAST_NAME);
        form.setUserEmail(USER_EMAIL);
        form.setGender(USER_GENDER);
        form.setUserNumber(USER_NUMBER);
        form.setDate(DATE);
    }
    @AfterTest
    public void afterTest(){
        driver.quit();
    }
}
