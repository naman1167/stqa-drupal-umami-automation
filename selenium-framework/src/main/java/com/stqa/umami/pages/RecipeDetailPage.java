package com.stqa.umami.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for an individual Recipe Detail Page.
 */
public class RecipeDetailPage {
    private final WebDriver driver;

    private final By heading = By.cssSelector("h1.page-title, h1");
    private final By bodyContent = By.cssSelector("main");

    public RecipeDetailPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getRecipeTitle() {
        return driver.findElement(heading).getText().trim();
    }

    public boolean hasIngredientsOrInstructions() {
        String text = driver.findElement(bodyContent).getText().toLowerCase();
        return text.contains("ingredients") || text.contains("preparation") || text.contains("instructions");
    }
}
