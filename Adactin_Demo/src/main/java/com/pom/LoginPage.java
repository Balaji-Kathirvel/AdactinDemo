package com.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Constructor injection
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.id("login");
    By errorMsg = By.xpath("//div[@class='auth_error']");

    // NEGATIVE + POSITIVE login
    public boolean login(String user, String pass) {

        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();

        // Negative case validation
        if (driver.findElements(errorMsg).size() > 0) {
            return false;
        }
        return true;
    }
}
