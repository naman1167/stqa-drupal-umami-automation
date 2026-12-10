package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Drupal User Login Page (/user/login).
 */
public class LoginPage {
    private final WebDriver driver;

    private final By usernameInput = By.id("edit-name");
    private final By passwordInput = By.id("edit-pass");
    private final By submitButton = By.id("edit-submit");
    private final By errorMessage = By.cssSelector(".messages--error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "user/login");
    }

    public void login(String username, String password) {
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitButton).click();
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(errorMessage).isEmpty();
    }
}
