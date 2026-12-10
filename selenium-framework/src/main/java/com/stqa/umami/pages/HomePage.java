package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the Drupal Umami Home Page.
 */
public class HomePage {
    private final WebDriver driver;

    private final By recipesNavLink = By.cssSelector("a[href*='/recipes']");
    private final By articlesNavLink = By.cssSelector("a[href*='/articles']");
    private final By searchInput = By.cssSelector("input[type='search'], input[name='keys']");
    private final By spanishSwitcher = By.cssSelector("a[hreflang='es']");
    private final By englishSwitcher = By.cssSelector("a[hreflang='en']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isNavVisible() {
        List<WebElement> recipes = driver.findElements(recipesNavLink);
        List<WebElement> articles = driver.findElements(articlesNavLink);
        return !recipes.isEmpty() && !articles.isEmpty();
    }

    public RecipesPage clickRecipesNav() {
        driver.findElement(recipesNavLink).click();
        return new RecipesPage(driver);
    }

    public ArticlesPage clickArticlesNav() {
        driver.findElement(articlesNavLink).click();
        return new ArticlesPage(driver);
    }

    public SearchResultsPage searchFor(String query) {
        List<WebElement> inputs = driver.findElements(searchInput);
        if (inputs.isEmpty()) {
            driver.get("http://umami-demo.ddev.site/en/search/node?keys=" + query);
        } else {
            WebElement input = inputs.get(0);
            input.clear();
            input.sendKeys(query, Keys.ENTER);
        }
        return new SearchResultsPage(driver);
    }

    public void switchToSpanish() {
        driver.findElement(spanishSwitcher).click();
    }

    public void switchToEnglish() {
        driver.findElement(englishSwitcher).click();
    }
}
