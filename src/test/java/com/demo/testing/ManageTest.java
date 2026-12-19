package com.demo.testing;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ManageTest extends BaseTest {

    @Test
    public void windowSizeTest() {
        driver.get(url);
        driver.manage().window().setSize(new Dimension(800, 600));

        Assert.assertEquals(driver.manage().window().getSize().getWidth(), 800);
    }

    @Test
    public void cookieTest() {
        driver.get(url);
        driver.manage().addCookie(new Cookie("myCookie", "hello"));

        Assert.assertEquals(driver.manage().getCookieNamed("myCookie").getValue(), "hello");

        driver.manage().deleteCookieNamed("myCookie");
        Assert.assertNull(driver.manage().getCookieNamed("myCookie"));
    }
}