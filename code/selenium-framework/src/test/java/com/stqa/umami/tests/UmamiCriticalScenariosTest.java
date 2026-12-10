package com.stqa.umami.tests;

import com.stqa.umami.base.BaseTest;
import com.stqa.umami.pages.ArticlesPage;
import com.stqa.umami.pages.ContactPage;
import com.stqa.umami.pages.HomePage;
import com.stqa.umami.pages.LoginPage;
import com.stqa.umami.pages.RecipeDetailPage;
import com.stqa.umami.pages.RecipesPage;
import com.stqa.umami.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * 6 Critical End-to-End UI Scenarios for Drupal Umami Demo.
 */
public class UmamiCriticalScenariosTest extends BaseTest {

    @Test(priority = 1, description = "Verify Home Page loads with Umami branding and primary navigation")
    public void verifyHomePageAndNavigation() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.getTitle().contains("Home"), "Page title should contain Home");
        Assert.assertTrue(homePage.isNavVisible(), "Primary navigation links should be visible");
    }

    @Test(priority = 2, description = "Verify Articles listing and Article Detail Page content")
    public void verifyArticlesListingAndDetail() {
        HomePage homePage = new HomePage(driver);
        ArticlesPage articlesPage = homePage.clickArticlesNav();
        Assert.assertTrue(articlesPage.getArticleCount() > 0, "Articles listing should display articles");

        articlesPage.openFirstArticle();
        Assert.assertFalse(articlesPage.getArticleTitle().isEmpty(), "Article title should not be empty");
        Assert.assertTrue(articlesPage.hasBodyContent(), "Article detail page should display body content");
    }

    @Test(priority = 3, description = "Verify Recipe Detail Page displays title, ingredients, and instructions")
    public void verifyRecipeDetailPageContent() {
        HomePage homePage = new HomePage(driver);
        RecipesPage recipesPage = homePage.clickRecipesNav();
        Assert.assertTrue(recipesPage.getRecipeCount() > 0, "Recipes listing should display recipes");

        RecipeDetailPage detailPage = recipesPage.openFirstRecipe();
        Assert.assertFalse(detailPage.getRecipeTitle().isEmpty(), "Recipe title should not be empty");
        Assert.assertTrue(detailPage.hasIngredientsOrInstructions(),
                "Recipe detail page should display ingredients or instructions");
    }

    @Test(priority = 4, description = "Verify Language Switcher changes URL/content from English to Spanish")
    public void verifyLanguageSwitcherEnToEs() {
        HomePage homePage = new HomePage(driver);
        homePage.switchToSpanish();
        Assert.assertTrue(driver.getCurrentUrl().contains("/es"), "URL should switch to /es");
        homePage.switchToEnglish();
        Assert.assertTrue(driver.getCurrentUrl().contains("/en"), "URL should switch back to /en");
    }

    @Test(priority = 5, description = "Verify Recipes listing page displays multiple recipe cards")
    public void verifyRecipesListingPage() {
        HomePage homePage = new HomePage(driver);
        RecipesPage recipesPage = homePage.clickRecipesNav();
        Assert.assertTrue(driver.getCurrentUrl().contains("/recipes"), "URL should contain /recipes");
        Assert.assertTrue(recipesPage.getRecipeCount() > 0,
                "Recipes listing page should display at least one recipe card");
    }

    @Test(priority = 6, description = "Verify Invalid User Login shows error message")
    public void verifyUserLoginValidation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(ConfigReader.get("baseUrl"));
        loginPage.login("invalid_user", "wrong_pass");
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for invalid credentials");
    }
}
