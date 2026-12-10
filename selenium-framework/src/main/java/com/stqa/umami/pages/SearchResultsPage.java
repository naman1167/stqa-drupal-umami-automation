package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Drupal Search Results Page.
 */
public class SearchResultsPage {
    private final WebDriver driver;

    private final By mainContent = By.cssSelector("main");
    private final By resultItems = By.cssSelector(".search-results li, ol.search-results > li");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getResultCount() {
        return driver.findElements(resultItems).size();
    }

    public boolean containsText(String keyword) {
        return driver.findElement(mainContent).getText().toLowerCase().contains(keyword.toLowerCase());
    }
}
