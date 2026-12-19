package com.demo.testing;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxTest extends BaseTest {

    @Test
    public void selectCheckboxTest() {
        driver.get(url + "/checkboxes");
        List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

        boxes.get(0).click();                       // pehla checkbox select karo
        Assert.assertTrue(boxes.get(0).isSelected());
    }

    @Test
    public void deselectCheckboxTest() {
        driver.get(url + "/checkboxes");
        List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

        boxes.get(1).click();                       // dusra checkbox pehle se selected hai
        Assert.assertFalse(boxes.get(1).isSelected());
    }
}