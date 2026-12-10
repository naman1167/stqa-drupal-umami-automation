# Requirements Traceability Matrix (RTM) — Drupal Umami Demo

| Req ID | Requirement Description | Test Case ID | Automation Tool | Script / Test Method | Execution Status | Defect ID |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **REQ-01** | Home page loads with branding & primary navigation | TC-01 | Selenium (POM) | `UmamiCriticalScenariosTest.verifyHomePageAndNavigation` | PASS | — |
| **REQ-02** | Users can browse Articles listing and read Article details | TC-02 | Selenium (POM) & Cypress | `verifyArticlesListingAndDetail` / `umami_recipe_flow.cy.js` | PASS | BUG-02 |
| **REQ-03** | Recipe detail page displays title, ingredients, and instructions | TC-03 | Selenium (POM) & Cypress | `verifyRecipeDetailPageContent` / `umami_recipe_flow.cy.js` | PASS | — |
| **REQ-04** | Users can switch site language between English and Spanish | TC-04 | Selenium (POM) | `verifyLanguageSwitcherEnToEs` | PASS | BUG-02 |
| **REQ-05** | Recipes listing page displays multiple recipe cards | TC-05 | Selenium (POM) | `verifyRecipesListingPage` | PASS | — |
| **REQ-06** | Invalid login credentials display an error message | TC-06 | Selenium (POM) | `verifyUserLoginValidation` | PASS | BUG-03 |
| **REQ-07** | System handles concurrent load on Home, Recipes, and Articles | TC-07..09 | Apache JMeter | `01_homepage_load_test.jmx`, `02_recipes_listing_load_test.jmx`, `03_articles_load_test.jmx` | READY | — |
