package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Drupal Umami Contact Form (/en/contact).
 */
public class ContactPage {
    private final WebDriver driver;

    private final By nameInput = By.cssSelector("input[name='name']");
    private final By emailInput = By.cssSelector("input[name='mail']");
    private final By subjectInput = By.cssSelector("input[name='subject[0][value]']");
    private final By messageTextarea = By.cssSelector("textarea[name='message[0][value]']");
    private final By submitButton = By.cssSelector("input[type='submit'][value*='Send'], button[type='submit']");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "en/contact");
    }

    public boolean areAllFormFieldsVisible() {
        return !driver.findElements(nameInput).isEmpty()
                && !driver.findElements(emailInput).isEmpty()
                && !driver.findElements(subjectInput).isEmpty()
                && !driver.findElements(messageTextarea).isEmpty()
                && !driver.findElements(submitButton).isEmpty();
    }
}
