package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the Drupal Umami Recipes Listing Page.
 */
public class RecipesPage {
    private final WebDriver driver;

    private final By recipeCards = By.cssSelector("article.node--type-recipe, .view-recipes .views-row");
    private final By firstRecipeLink = By.cssSelector("article.node--type-recipe a, .view-recipes .views-row a");
    private final By categoryLinks = By.cssSelector("a[href*='/recipe-category/']");

    public RecipesPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getRecipeCount() {
        List<WebElement> cards = driver.findElements(recipeCards);
        return cards.size();
    }

    public RecipeDetailPage openFirstRecipe() {
        driver.findElement(firstRecipeLink).click();
        return new RecipeDetailPage(driver);
    }

    public boolean hasCategoryFilters() {
        return !driver.findElements(categoryLinks).isEmpty();
    }

    public void clickFirstCategory() {
        driver.findElement(categoryLinks).click();
    }
}
