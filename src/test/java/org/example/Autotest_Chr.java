package org.example;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Autotest_Chr {
    protected static WebDriver crh_driver; // поле класса
    private static String baseAddress = "http://217.74.37.176/?route=account/register&language=ru-ru";

    @BeforeClass
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\Ivan\\IdeaProjects\\autotes-practic\\src\\test\\resources\\chromedriver.exe");

        crh_driver = new ChromeDriver(); // присваиваем полю класса
        crh_driver.get(baseAddress);
    }

    @After
    public void checkPage(){
        if(!baseAddress.equals(crh_driver.getCurrentUrl())) {
            crh_driver.manage().deleteAllCookies();
            crh_driver.navigate().to(baseAddress);
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public static void tearDown() {
        if (crh_driver != null) {
            crh_driver.quit();
        }
    }
}
