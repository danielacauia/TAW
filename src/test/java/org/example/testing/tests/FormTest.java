package org.example.testng.tests;

import org.example.pom.DemoqaForm;
import org.example.pom.SubmitForm;
import org.example.utils.SeleniumDriver;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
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
    public static String USER_NUMBER = "0607398600";
    public static String DATE = "3 May 2007";
    public static String SUBJECT = "Maths";
    public static String HOBBY = "Music";
    public static String STATE = "Rajasthan";
    public static String CITY = "Jaipur";
    @BeforeTest
    public void beforeTest(){
        driver = SeleniumDriver.getRemoteDriver();
        driver.manage().window().maximize();

    }
    @Test
    public void formTest() throws InterruptedException {
        System.out.println("Start Test");
        driver.get(URI);
        DemoqaForm form = new DemoqaForm(driver);
        form.setFirstName(FIRST_NAME);
        form.setLastName(LAST_NAME);
        form.setUserEmail(USER_EMAIL);
        form.setGender(USER_GENDER);
        form.setUserNumber(USER_NUMBER);
        form.setDate(DATE);
        form.setSubject(SUBJECT);
        form.setHobby(HOBBY);
        form.setState(STATE);
        form.setCity(CITY);
        form.submit();

        SubmitForm submitForm = new SubmitForm(driver);
        String actualStudentName = submitForm.getStudentName();
        Assert.assertEquals(actualStudentName,FIRST_NAME + " " +LAST_NAME);
        Thread.sleep(10000);
        System.out.println("Finish test");
    }
    @AfterTest
    public void afterTest(){
        driver.quit();
    }

}
