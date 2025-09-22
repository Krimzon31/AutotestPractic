package org.example;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.Assert.assertEquals;

public class Test_Case_Edg extends Autotest_Edg {
    String urlBefore;

    //метод включения переключателей и нажатия на кнопку
    public void switchesAndButtonClick(WebDriver driver) {
        //находим объекты
        WebElement newsSwitch = driver.findElement(By.xpath("//input[@type='checkbox'  and @name='newsletter']"));
        WebElement agreeSwitch = driver.findElement(By.xpath("//input[@type='checkbox'  and @name='agree']"));
        WebElement buttonContinue = driver.findElement(By.xpath("//button[text()='Продолжить']"));

        //листаем страницу до объекта кнопки чтобы захватить и переключатели т.к. они выше кнопки
        scroll(buttonContinue);

        if (!newsSwitch.isSelected()) {
            newsSwitch.click();
        }
        if (!agreeSwitch.isSelected()) {
            agreeSwitch.click();
        }

        //сохраняем адрес, так как после нажатия кнопки может измениться, это нужно дя проверки
        urlBefore = driver.getCurrentUrl();
        buttonContinue.click();
    }

    //ввод информации в текстовые поля
    public void otherDataInput(WebDriver driver, String name, String lastname, String email, String password) {
        String inputNameXpath = "//input[@placeholder='Имя']";
        WebElement inputName = edg_driver.findElement(By.xpath(inputNameXpath));
        scroll(inputName);
        inputName.clear();
        inputName.sendKeys(name);
        WebElement inputLastName = driver.findElement(By.xpath("//input[@placeholder='Фамилия']"));
        inputLastName.clear();
        inputLastName.sendKeys(lastname);
        WebElement inputMail = driver.findElement(By.xpath("//input[@placeholder='E-Mail']"));
        inputMail.clear();
        inputMail.sendKeys(email);
        WebElement inputPassword = driver.findElement(By.xpath("//input[@placeholder='Пароль']"));
        inputPassword.clear();
        inputPassword.sendKeys(password);
    }

    //метод пролистывания страницы вниз
    public void scroll(WebElement element){

        ((JavascriptExecutor) edg_driver).executeScript("arguments[0].scrollIntoView(true);", element);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testRegistrationWithoutInputName() {

        otherDataInput(edg_driver, "Дмитрий", "Снежок", "d.snegok@mail.ru", "1*2*3*3*2*1D_5@8S_neg*0K");
        switchesAndButtonClick(edg_driver);


        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertEquals("URL изменился, регистрация, прошла", urlBefore, edg_driver.getCurrentUrl());
    }

    @Test
    public void testRegistrationIncorrectEmail() {
        otherDataInput(edg_driver, "Дмитрий", "Снежок", "d.snegokmail.ru", "1*2*3*3*2*1D_5@8S_neg*0K");
        switchesAndButtonClick(edg_driver);

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertEquals("URL изменился, регистрация, прошла", urlBefore, edg_driver.getCurrentUrl());
    }

    @Test
    public void testRegistrationWithNameMaxSize() {
        otherDataInput(edg_driver, "йцукенгшщзхъфывапролджэячсмить", "йцукенгшщзхъфывапролджэячсмить", "qwertyuiopasdfd.snegok@mail.ru", "qwertyuiop[]asdfghjkl;’zxcvbn");
        switchesAndButtonClick(edg_driver);

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertEquals("URL изменился, регистрация, прошла", urlBefore, edg_driver.getCurrentUrl());
    }
}
