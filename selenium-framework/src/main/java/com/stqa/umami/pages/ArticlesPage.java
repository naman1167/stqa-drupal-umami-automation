package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Drupal Umami Articles Listing and Detail Pages.
 */
public class ArticlesPage {
    private final WebDriver driver;

    private final By articleCards = By.cssSelector("article.node--type-article, .view-articles .views-row");
    private final By firstArticleLink = By.cssSelector("article.node--type-article a, .view-articles .views-row a");
    private final By articleHeading = By.cssSelector("h1.page-title, h1");
    private final By mainContent = By.cssSelector("main");

    public ArticlesPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getArticleCount() {
        return driver.findElements(articleCards).size();
    }

    public void openFirstArticle() {
        driver.findElement(firstArticleLink).click();
    }

    public String getArticleTitle() {
        return driver.findElement(articleHeading).getText().trim();
    }

    public boolean hasBodyContent() {
        return driver.findElement(mainContent).getText().trim().length() > 50;
    }
}
