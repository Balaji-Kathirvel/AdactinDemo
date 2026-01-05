package com.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.io.Files;

public class BaseMethods {

	protected WebDriver driver;
	protected Actions actions;
	protected JavascriptExecutor js;

	// ================== BROWSER SETUP ==================

	@BeforeClass
	public void launchBrowser() {

		String browser = "chrome"; // change if needed

		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Balaji\\eclipse-workspace\\Adactin_Demo\\Driver\\chromedriver.exe");
			driver = new ChromeDriver();

		} else if (browser.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.gecko.driver",
					"C:\\Users\\Balaji\\eclipse-workspace\\Adactin_Demo\\Driver\\geckodriver.exe");
			driver = new FirefoxDriver();

		} else if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver",
					"C:\\Users\\Balaji\\eclipse-workspace\\Adactin_Demo\\Driver\\msedgedriver.exe");
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://adactinhotelapp.com/index.php");
	}

//	@AfterClass
//	public void closeBrowser() {
//		driver.quit();
//	}

	// ================== NAVIGATION ==================

	public void refresh() {
		driver.navigate().refresh();
	}

	public void navigateTo(String url) {
		driver.navigate().to(url);
	}

	public void back() {
		driver.navigate().back();
	}

	public void forward() {
		driver.navigate().forward();
	}

	// ================== WEBELEMENT ACTIONS ==================

	public void click(WebElement element) {
		element.click();
	}

	public void sendKeys(WebElement element, String value) {
		element.clear();
		element.sendKeys(value);
	}

	public String getText(WebElement element) {
		return element.getText();
	}

	public String getAttribute(WebElement element, String attr) {
		return element.getAttribute(attr);
	}

	// ================== DROPDOWN METHODS ==================

	public void selectByIndex(WebElement element, int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}

	public void selectByValue(WebElement element, String value) {
		Select select = new Select(element);
		select.selectByValue(value);
	}

	public void selectByVisibleText(WebElement element, String text) {
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}

	// ================== ALERT METHODS ==================

	public void acceptAlert() {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	public void dismissAlert() {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public void sendKeysToAlert(String value) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(value);
		alert.accept();
	}

	// ================== ACTIONS CLASS ==================

	public void moveToElement(WebElement element) {
		actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	public void doubleClick(WebElement element) {
		actions = new Actions(driver);
		actions.doubleClick(element).perform();
	}

	public void rightClick(WebElement element) {
		actions = new Actions(driver);
		actions.contextClick(element).perform();
	}

	// ================== JAVASCRIPT EXECUTOR ==================

	public void jsClick(WebElement element) {
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	public void scrollIntoView(WebElement element) {
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void scrollDown(int pixels) {
		js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0," + pixels + ")");
	}

	// ================== SCREENSHOT ==================

	public void takeScreenshot(String path) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(path);
		Files.copy(source, target);
	}

	// ================== FRAME HANDLING ==================

	public void switchToFrame(WebElement frame) {
		driver.switchTo().frame(frame);
	}

	public void switchToDefaultContent() {
		driver.switchTo().defaultContent();
	}

	// ================== WINDOW HANDLING ==================

	public void switchToWindow(String windowId) {
		driver.switchTo().window(windowId);
	}

	// ================== FIND ELEMENT SHORTCUT ==================

	public WebElement find(By locator) {
		return driver.findElement(locator);
	}
}
