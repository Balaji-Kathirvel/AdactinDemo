package com.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class BookHotelPage {

	WebDriver driver;

	By firstName = By.id("first_name");
	By lastName = By.id("last_name");
	By address = By.id("address");
	By ccNum = By.id("cc_num");
	By cvv = By.id("cc_cvv");
	By cardType = By.id("cc_type");
	By month = By.name("cc_exp_month");
	By year = By.id("cc_exp_year");
	By bookNow = By.id("book_now");
	By orderNo = By.id("order_no");

	public BookHotelPage(WebDriver driver) {
		this.driver = driver;
	}

	public void bookHotel() {
		driver.findElement(firstName).sendKeys("Balaji");
		driver.findElement(lastName).sendKeys("K");
		driver.findElement(address).sendKeys("103 xyz road");
		driver.findElement(ccNum).sendKeys("12365457887456321");
		new Select(driver.findElement(cardType)).selectByValue("AMEX");
		new Select(driver.findElement(month)).selectByVisibleText("March");
		new Select(driver.findElement(year)).selectByValue("2027");

		driver.findElement(cvv).sendKeys("123");
		driver.findElement(bookNow).click();
	}

	public String getOrderNo() {
		return driver.findElement(orderNo).getAttribute("value");
	}
}
