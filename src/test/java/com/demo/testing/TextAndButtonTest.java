package com.demo.testing;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextAndButtonTest extends BaseTest {

    @Test
    public void loginTest() {
        driver.get(url + "/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String msg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(msg.contains("You logged into a secure area!"));
    }

    @Test
    public void addElementButtonTest() {
        driver.get(url + "/add_remove_elements/");
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();

        Assert.assertTrue(driver.findElement(By.className("added-manually")).isDisplayed());
    }
}