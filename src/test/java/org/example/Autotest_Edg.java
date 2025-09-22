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
        // проверяем, не обновилась ли страница после теста, если обновилась - меняем email,
        // очищаем данные и возвращаемся на страницу регистрации для последующих тестов
        // ждём какое-то время, чтобы страница обновилась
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

    public void test() {

        System.setProperty("webdriver.edge.driver", "C:\\Users\\Ivan\\IdeaProjects\\autotes-practic\\src\\test\\resources\\msedgedriver.exe");
        WebDriver edg_driver = new EdgeDriver();
        edg_driver.manage().window().maximize();

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Ivan\\IdeaProjects\\autotes-practic\\src\\test\\resources\\chromedriver.exe");
        WebDriver chr_driver = new ChromeDriver();
        chr_driver.manage().window().maximize();

        // Добавьте тестовые действия
        edg_driver.get("https://www.example.com");
        chr_driver.get("https://www.example.com");

        // Не забудьте закрыть драйвер
        edg_driver.quit();
        chr_driver.quit();
    }
}
