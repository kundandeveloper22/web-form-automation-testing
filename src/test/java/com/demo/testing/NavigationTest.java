package com.demo.testing;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test
    public void backForwardTest() {
        driver.get(url + "/login");
        driver.navigate().to(url + "/checkboxes");

        driver.navigate().back();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));

        driver.navigate().forward();
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkboxes"));
    }

    @Test
    public void refreshAndTitleTest() {
        driver.get(url + "/login");
        driver.navigate().refresh();

        Assert.assertEquals(driver.getTitle(), "The Internet");
    }
}