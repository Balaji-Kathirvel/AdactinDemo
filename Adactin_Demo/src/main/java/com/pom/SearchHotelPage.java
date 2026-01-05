package com.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SearchHotelPage {

    WebDriver driver;

    By location = By.id("location");
    By hotels = By.name("hotels");
    By roomType = By.id("room_type");
    By roomNos = By.id("room_nos");
    By submitBtn = By.id("Submit");

    public SearchHotelPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchHotel() {
        new Select(driver.findElement(location)).selectByValue("Melbourne");
        new Select(driver.findElement(hotels)).selectByIndex(3);
        new Select(driver.findElement(roomType)).selectByVisibleText("Double");
        new Select(driver.findElement(roomNos)).selectByValue("2");
        driver.findElement(submitBtn).click();
    }
}
