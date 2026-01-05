package com.runner;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseMethods;
import com.pom.BookHotelPage;
import com.pom.LoginPage;
import com.pom.SearchHotelPage;
import com.pom.SelectHotelPage;

public class AdactinPositiveTest extends BaseMethods {

	@Test(priority = 1)
	public void loginTest() throws InterruptedException {

		LoginPage login = new LoginPage(driver);

		// NEGATIVE LOGIN
		boolean result = login.login("Balajikathir", "kathirvel");

		Assert.assertFalse(result, "Negative login should fail");
		System.out.println("Negative login validated successfully");

		// POSITIVE LOGIN
		Thread.sleep(4000);
		boolean success = login.login("Balajikathir", "Balaji@123");

		Assert.assertTrue(success, "Positive login should pass");
		System.out.println("Positive login successful");
	}

	@Test(priority = 2, dependsOnMethods = "loginTest")
	public void searchHotelTest() throws InterruptedException {
		Thread.sleep(5000);

		SearchHotelPage search = new SearchHotelPage(driver);
		search.searchHotel();
		System.out.println("Hotel search successful");
	}

	@Test(priority = 3, dependsOnMethods = "searchHotelTest")
	public void selectHotelTest() throws InterruptedException {
		Thread.sleep(5000);

		SelectHotelPage select = new SelectHotelPage(driver);
		select.selectHotel();
		Thread.sleep(5000);

		System.out.println("Hotel selected successfully");
	}

	@Test(priority = 4, dependsOnMethods = "selectHotelTest")
	public void bookHotelTest() throws InterruptedException {
		Thread.sleep(5000);

		BookHotelPage book = new BookHotelPage(driver);
		book.bookHotel();

		String orderNo = book.getOrderNo();
		Thread.sleep(5000);
		System.out.println("Order Number: " + orderNo);

		Assert.assertNotNull(orderNo, "Order number should be generated");
	}
}
