describe("Drupal Umami Demo - E2E UI Flow", () => {
  it("Navigates Recipes and Articles and verifies detail content", () => {
    cy.visit("/");
    cy.title().should("include", "Home");

    cy.get("a[href*='/recipes']").first().click();
    cy.url().should("include", "/recipes");
    cy.get("article.node--type-recipe a, .view-recipes .views-row a").first().click();
    cy.get("h1").should("not.be.empty");
    cy.get("main").invoke("text").should("match", /ingredients|preparation|instructions/i);

    cy.get("a[href*='/articles']").first().click();
    cy.url().should("include", "/articles");
    cy.get("article.node--type-article a, .view-articles .views-row a").first().click();
    cy.get("h1").should("not.be.empty");
  });
});
