package com.demo.testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeysTest extends BaseTest {

    @Test
    public void pressKeyTest() {
        driver.get(url + "/key_presses");
        driver.findElement(By.id("target")).sendKeys(Keys.SPACE);

        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, "You entered: SPACE");
    }

    @Test
    public void enterKeyLoginTest() {
        driver.get(url + "/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!", Keys.ENTER);

        String msg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(msg.contains("You logged into a secure area!"));
    }
}