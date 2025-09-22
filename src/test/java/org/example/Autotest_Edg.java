package org.example;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Autotest_Edg {
    protected static WebDriver edg_driver; // поле класса
    private static String baseAddress = "http://217.74.37.176/?route=account/register&language=ru-ru";

    @BeforeClass
    public static void setUp() {
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\Ivan\\IdeaProjects\\autotes-practic\\src\\test\\resources\\msedgedriver.exe");

        edg_driver = new EdgeDriver(); // присваиваем полю класса
        edg_driver.get(baseAddress);
    }

    @After
    public void checkPage(){
        if(!baseAddress.equals(edg_driver.getCurrentUrl())) {
            edg_driver.manage().deleteAllCookies();
            edg_driver.navigate().to(baseAddress);
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public static void tearDown() {
        if (edg_driver != null) {
            edg_driver.quit();
        }
    }
}
