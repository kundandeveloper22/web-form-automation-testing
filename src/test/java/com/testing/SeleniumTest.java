package com.testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.Keys;

public class SeleniumTest {

	WebDriver driver;
	String url = "https://www.selenium.dev/selenium/web/web-form.html";

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.get(url);
	}

	// 1. text test
	@Test
	public void textTest() {
		WebElement text = driver.findElement(By.name("my-text"));
		text.sendKeys("a/b test");
		String value = text.getAttribute("value");
		Assert.assertTrue(value.contains("a/b test"));
		System.out.println("Text test Passed!");
	}

	// 2. button test
	@Test
	public void buttonTest() {
		WebElement btn = driver.findElement(By.xpath("//button[text()='Submit']"));
		Assert.assertTrue(btn.isDisplayed());
		Assert.assertTrue(btn.isEnabled());
		System.out.println("Button test passed!");
	}

	// 3.checkbox test
	@Test
	public void checkTest() {
		WebElement check = driver.findElement(By.id("my-check-1"));
		Assert.assertTrue(check.isSelected());
		System.out.println("Checkbox test passed!");
	}

	// 4 click
	@Test
	public void clickTest() {
		WebElement w = driver.findElement(By.id("my-check-2"));
		if (!w.isSelected()) {
			w.click();
		}
		Assert.assertTrue(w.isSelected());
		System.out.println("Click test passed!");
	}

	// 5.keys test
	@Test
	public void keyTest() {
		WebElement text = driver.findElement(By.name("my-text"));
		text.sendKeys("Shital Pandey!");
		Assert.assertEquals(text.getAttribute("value"), "Shital Pandey!");

		// select all + copy
		text.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		text.sendKeys(Keys.chord(Keys.CONTROL, "c"));

		// delete (selected text hat jayega)
		text.sendKeys(Keys.DELETE);
		Assert.assertEquals(text.getAttribute("value"), "");

		// paste (copy kiya hua text wapas aayega)
		text.sendKeys(Keys.chord(Keys.CONTROL, "v"));
		Assert.assertEquals(text.getAttribute("value"), "Shital Pandey!");

		// select all + cut
		text.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		text.sendKeys(Keys.chord(Keys.CONTROL, "x"));
		Assert.assertEquals(text.getAttribute("value"), "");

		// paste again
		text.sendKeys(Keys.chord(Keys.CONTROL, "v"));
		Assert.assertEquals(text.getAttribute("value"), "Shital Pandey!");

		System.out.println("Key test passed!");
	}

	// 6.navigation test
	@Test
	public void navigationTest() {
		driver.navigate().to("https://www.selenium.dev/selenium/web/index.html");
		Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));

		driver.navigate().back();
		Assert.assertTrue(driver.getCurrentUrl().contains("web-form.html"));

		driver.navigate().forward();
		Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));

		driver.navigate().refresh();
		Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));
		System.out.println("Navigation test passed!");
	}

	// 7.manage test
	@Test
	public void manageTest() {
		driver.manage().window().maximize();

		Cookie cookie = new Cookie("user", "shital");
		driver.manage().addCookie(cookie);
		Assert.assertEquals(driver.manage().getCookieNamed("user").getValue(), "shital");

		driver.manage().deleteCookieNamed("user");
		Assert.assertNull(driver.manage().getCookieNamed("user"));
		System.out.println("Manage test passed!");
	}

	// 8.windows test
	@Test
	public void windowTest() {
		String parent = driver.getWindowHandle();

		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.selenium.dev/selenium/web/index.html");
		Assert.assertEquals(driver.getWindowHandles().size(), 2);

		driver.close();
		driver.switchTo().window(parent);
		Assert.assertEquals(driver.getTitle(), "Web form");
		System.out.println("Window test passed!");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}