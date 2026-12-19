package com.demo.testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WindowsTest extends BaseTest {

    @Test
    public void switchToNewWindowTest() {
        driver.get(url + "/windows");
        String parent = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);   // naye window par jao
            }
        }
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "New Window");

        driver.close();                             // naya window band karo
        driver.switchTo().window(parent);           // wapas pehle window par aao
    }

    @Test
    public void openNewTabTest() {
        driver.get(url);
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(url + "/checkboxes");

        Assert.assertEquals(driver.getWindowHandles().size(), 2);
    }
}