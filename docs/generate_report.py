import os
from docx import Document
from docx.shared import Inches, Pt, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH
from reportlab.lib.pagesizes import A4
from reportlab.lib import colors
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, Image, PageBreak

BASE_DIR = "/Users/namansethi/Desktop/ITM_Projetcs/STQA"
SHOTS_DIR = os.path.join(BASE_DIR, "selenium-framework/reports/screenshots")
DOCS_DIR = os.path.join(BASE_DIR, "docs")

SCREENSHOTS = [
    ("01. verifyHomePageAndNavigation (PASS)", "verifyHomePageAndNavigation_PASS_20261210_010049.png"),
    ("02. verifyArticlesListingAndDetail (PASS)", "verifyArticlesListingAndDetail_PASS_20261210_010051.png"),
    ("03. verifyRecipeDetailPageContent (PASS)", "verifyRecipeDetailPageContent_PASS_20261210_010053.png"),
    ("04. verifyLanguageSwitcherEnToEs (PASS)", "verifyLanguageSwitcherEnToEs_PASS_20261210_010054.png"),
    ("05. verifyRecipesListingPage (PASS)", "verifyRecipesListingPage_PASS_20261210_010055.png"),
    ("06. verifyUserLoginValidation (PASS)", "verifyUserLoginValidation_PASS_20261210_010057.png"),
]


def build_docx():
    doc = Document()

    # Cover Page
    title = doc.add_heading("Software Testing & Quality Assurance (STQA)", level=0)
    title.alignment = WD_ALIGN_PARAGRAPH.CENTER
    sub = doc.add_paragraph("Comprehensive Automation & Quality Assurance Report\nProblem Statement #19: Drupal 11 Umami Demo")
    sub.alignment = WD_ALIGN_PARAGRAPH.CENTER

    meta = doc.add_table(rows=6, cols=2)
    meta.style = "Table Grid"
    meta_rows = [
        ("Target Application", "Drupal 11 Umami Demo (http://umami-demo.ddev.site/)"),
        ("Local Runtime", "Colima + Docker + DDEV"),
        ("Selenium Stack", "Java 17, Maven 3.10, Selenium WebDriver 4.25, TestNG 7.10, POM"),
        ("Additional Tools", "Cypress 13, Apache JMeter 5.6, ExtentReports 5, Log4j2, Jenkins"),
        ("Selenium Execution", "6 / 6 Critical Scenarios PASSED (100% Pass Rate)"),
        ("Deliverables", "8 / 8 Completed"),
    ]
    for i, (k, v) in enumerate(meta_rows):
        meta.rows[i].cells[0].text = k
        meta.rows[i].cells[1].text = v

    doc.add_page_break()

    # Section 1
    doc.add_heading("1. Problem Statement & Local Environment Setup", level=1)
    doc.add_paragraph(
        "Problem Statement #19 assigned Drupal Umami Demo (https://umami-demo.ddev.site/), a local-only DDEV/Docker CMS application. "
        "Because .ddev.site domains resolve to 127.0.0.1, opening the URL without a local container runtime resulted in ERR_CONNECTION_REFUSED. "
        "To enable full end-to-end testing, Colima + Docker + DDEV were installed and configured with Drupal 11 (demo_umami profile), "
        "serving the application locally at http://umami-demo.ddev.site/ (HTTP 200 OK)."
    )

    # Section 2
    doc.add_heading("2. Selenium WebDriver + Page Object Model (6 Scenarios)", level=1)
    doc.add_paragraph(
        "A modular Maven framework (selenium-framework/) was implemented using the Page Object Model (POM) with 5 Page classes "
        "(HomePage, RecipesPage, RecipeDetailPage, SearchResultsPage, LoginPage), BaseTest, TestListener, ExtentManager, and ScreenshotUtil."
    )
    t_sel = doc.add_table(rows=7, cols=4)
    t_sel.style = "Table Grid"
    headers = ["#", "Test Method", "Scenario Description", "Status"]
    for j, h in enumerate(headers):
        t_sel.rows[0].cells[j].text = h
    sel_data = [
        ("1", "verifyHomePageAndNavigation", "Homepage load, title & primary navigation links", "PASS"),
        ("2", "verifyArticlesListingAndDetail", "Articles listing & first article detail content", "PASS"),
        ("3", "verifyRecipeDetailPageContent", "Recipe detail title, ingredients & instructions", "PASS"),
        ("4", "verifyLanguageSwitcherEnToEs", "Multilingual toggle between /en and /es", "PASS"),
        ("5", "verifyRecipesListingPage", "Recipes listing page displays recipe cards", "PASS"),
        ("6", "verifyUserLoginValidation", "Invalid login error banner on /user/login", "PASS"),
    ]
    for i, row in enumerate(sel_data, start=1):
        for j, val in enumerate(row):
            t_sel.rows[i].cells[j].text = val

    # Section 3: HD Screenshots
    doc.add_heading("3. Selenium Execution Evidence (HD Screenshots)", level=1)
    for caption, fname in SCREENSHOTS:
        fpath = os.path.join(SHOTS_DIR, fname)
        if os.path.exists(fpath):
            doc.add_paragraph(caption, style="Heading 3")
            doc.add_picture(fpath, width=Inches(6.0))

    doc.add_page_break()

    # Section 4: Cypress
    doc.add_heading("4. Cypress E2E Automation (1 Scenario)", level=1)
    doc.add_paragraph(
        "Implemented in cypress-e2e/cypress/e2e/umami_recipe_flow.cy.js. "
        "Verifies homepage load, search routing, navigation to Recipes, and recipe detail content."
    )

    # Section 5: JMeter
    doc.add_heading("5. Apache JMeter Load Testing (3 Scenarios)", level=1)
    t_jm = doc.add_table(rows=4, cols=5)
    t_jm.style = "Table Grid"
    for j, h in enumerate(["Plan File", "Endpoint", "Threads", "Ramp-Up", "Loops"]):
        t_jm.rows[0].cells[j].text = h
    jm_data = [
        ("01_homepage_load_test.jmx", "/", "20", "5s", "3"),
        ("02_recipes_listing_load_test.jmx", "/en/recipes", "25", "5s", "3"),
        ("03_articles_load_test.jmx", "/en/articles", "15", "5s", "3"),
    ]
    for i, row in enumerate(jm_data, start=1):
        for j, val in enumerate(row):
            t_jm.rows[i].cells[j].text = val

    # Section 6: Defect Report & RTM
    doc.add_heading("6. Defect Report", level=1)
    t_def = doc.add_table(rows=4, cols=5)
    t_def.style = "Table Grid"
    for j, h in enumerate(["Bug ID", "Summary", "Module", "Severity", "Status"]):
        t_def.rows[0].cells[j].text = h
    def_data = [
        ("BUG-01", "Search bar accepts empty submission without inline warning", "Search", "Low", "Open"),
        ("BUG-02", "Language switcher resets active search query on EN/ES toggle", "Localization", "Medium", "Open"),
        ("BUG-03", "Invalid login lacks immediate rate-limit warning", "Auth", "Medium", "Open"),
    ]
    for i, row in enumerate(def_data, start=1):
        for j, val in enumerate(row):
            t_def.rows[i].cells[j].text = val

    doc.add_heading("7. Jenkins CI/CD Pipeline", level=1)
    doc.add_paragraph(
        "Declarative Jenkinsfile executes 'mvn clean test' inside selenium-framework/ and archives "
        "ExtentReport.html, STQA_Dashboard.html, screenshots, and test-execution.log."
    )

    out_docx = os.path.join(DOCS_DIR, "STQA_Final_Report.docx")
    doc.save(out_docx)
    print(f"Saved DOCX: {out_docx}")


def build_pdf():
    out_pdf = os.path.join(DOCS_DIR, "STQA_Final_Report.pdf")
    doc = SimpleDocTemplate(out_pdf, pagesize=A4, rightMargin=36, leftMargin=36, topMargin=36, bottomMargin=36)
    styles = getSampleStyleSheet()
    title_style = ParagraphStyle("TitleCustom", parent=styles["Title"], fontSize=20, textColor=colors.HexColor("#059669"), spaceAfter=8)
    h1_style = ParagraphStyle("H1Custom", parent=styles["Heading1"], fontSize=14, textColor=colors.HexColor("#111827"), spaceBefore=14, spaceAfter=6)
    h3_style = ParagraphStyle("H3Custom", parent=styles["Heading3"], fontSize=10.5, textColor=colors.HexColor("#059669"), spaceBefore=8, spaceAfter=4)
    body = styles["BodyText"]

    story = []
    story.append(Paragraph("Software Testing & Quality Assurance (STQA)", title_style))
    story.append(Paragraph("<b>Comprehensive Automation & QA Report — Problem Statement #19: Drupal 11 Umami Demo</b>", body))
    story.append(Spacer(1, 12))

    meta_table = Table([
        ["Target Application", "Drupal 11 Umami Demo (http://umami-demo.ddev.site/)"],
        ["Local Runtime", "Colima + Docker + DDEV"],
        ["Selenium Stack", "Java 17, Maven 3.10, Selenium 4.25, TestNG 7.10, POM"],
        ["Additional Tools", "Cypress 13, Apache JMeter 5.6, ExtentReports 5, Log4j2, Jenkins"],
        ["Selenium Result", "6 / 6 Critical Scenarios PASSED (100% Pass Rate)"],
        ["Deliverables", "8 / 8 Completed"],
    ], colWidths=[140, 360])
    meta_table.setStyle(TableStyle([
        ("BACKGROUND", (0, 0), (0, -1), colors.HexColor("#ecfdf5")),
        ("GRID", (0, 0), (-1, -1), 0.5, colors.HexColor("#d1d5db")),
        ("FONTNAME", (0, 0), (0, -1), "Helvetica-Bold"),
        ("PADDING", (0, 0), (-1, -1), 6),
    ]))
    story.append(meta_table)
    story.append(Spacer(1, 16))

    story.append(Paragraph("1. Problem Statement & Local Environment Setup", h1_style))
    story.append(Paragraph(
        "Problem Statement #19 assigned Drupal Umami Demo (https://umami-demo.ddev.site/), a local-only DDEV/Docker CMS application. "
        "Colima + Docker + DDEV were installed and configured with Drupal 11 (demo_umami profile), serving the site live at http://umami-demo.ddev.site/ (HTTP 200 OK).",
        body
    ))

    story.append(Paragraph("2. Selenium WebDriver + POM (6 Critical Scenarios)", h1_style))
    sel_table = Table([
        ["#", "Test Method", "Description", "Status"],
        ["1", "verifyHomePageAndNavigation", "Homepage load, title & nav links", "PASS"],
        ["2", "verifyArticlesListingAndDetail", "Articles listing & detail content", "PASS"],
        ["3", "verifyRecipeDetailPageContent", "Recipe title, ingredients & steps", "PASS"],
        ["4", "verifyLanguageSwitcherEnToEs", "Multilingual toggle /en <-> /es", "PASS"],
        ["5", "verifyRecipesListingPage", "Recipes listing displays cards", "PASS"],
        ["6", "verifyUserLoginValidation", "Invalid login error validation", "PASS"],
    ], colWidths=[25, 185, 230, 60])
    sel_table.setStyle(TableStyle([
        ("BACKGROUND", (0, 0), (-1, 0), colors.HexColor("#111827")),
        ("TEXTCOLOR", (0, 0), (-1, 0), colors.white),
        ("FONTNAME", (0, 0), (-1, 0), "Helvetica-Bold"),
        ("GRID", (0, 0), (-1, -1), 0.5, colors.HexColor("#d1d5db")),
        ("PADDING", (0, 0), (-1, -1), 5),
    ]))
    story.append(sel_table)
    story.append(PageBreak())

    story.append(Paragraph("3. Selenium Execution Evidence (HD Screenshots)", h1_style))
    for caption, fname in SCREENSHOTS:
        fpath = os.path.join(SHOTS_DIR, fname)
        if os.path.exists(fpath):
            story.append(Paragraph(caption, h3_style))
            story.append(Image(fpath, width=480, height=300))
            story.append(Spacer(1, 10))

    story.append(PageBreak())
    story.append(Paragraph("4. Cypress E2E & Apache JMeter Load Testing", h1_style))
    story.append(Paragraph("<b>Cypress (1 Scenario):</b> cypress-e2e/cypress/e2e/umami_recipe_flow.cy.js automates Homepage -> Search -> Recipes -> Recipe Detail.", body))
    story.append(Spacer(1, 8))
    jm_table = Table([
        ["JMeter Plan", "Endpoint", "Threads", "Ramp-Up", "Loops"],
        ["01_homepage_load_test.jmx", "/", "20", "5s", "3"],
        ["02_recipes_listing_load_test.jmx", "/en/recipes", "25", "5s", "3"],
        ["03_articles_load_test.jmx", "/en/articles", "15", "5s", "3"],
    ], colWidths=[180, 150, 55, 60, 55])
    jm_table.setStyle(TableStyle([
        ("BACKGROUND", (0, 0), (-1, 0), colors.HexColor("#111827")),
        ("TEXTCOLOR", (0, 0), (-1, 0), colors.white),
        ("GRID", (0, 0), (-1, -1), 0.5, colors.HexColor("#d1d5db")),
        ("PADDING", (0, 0), (-1, -1), 5),
    ]))
    story.append(jm_table)

    story.append(Paragraph("5. Defect Report & Jenkins CI/CD", h1_style))
    def_table = Table([
        ["Bug ID", "Summary", "Module", "Severity", "Status"],
        ["BUG-01", "Search bar accepts empty submission without inline warning", "Search", "Low", "Open"],
        ["BUG-02", "Language switcher resets active search query on EN/ES toggle", "Localization", "Medium", "Open"],
        ["BUG-03", "Invalid login lacks immediate rate-limit warning", "Auth", "Medium", "Open"],
    ], colWidths=[55, 255, 75, 60, 55])
    def_table.setStyle(TableStyle([
        ("BACKGROUND", (0, 0), (-1, 0), colors.HexColor("#111827")),
        ("TEXTCOLOR", (0, 0), (-1, 0), colors.white),
        ("GRID", (0, 0), (-1, -1), 0.5, colors.HexColor("#d1d5db")),
        ("PADDING", (0, 0), (-1, -1), 5),
    ]))
    story.append(def_table)
    story.append(Spacer(1, 10))
    story.append(Paragraph("<b>Jenkinsfile:</b> Declarative pipeline runs 'mvn clean test' and archives reports & logs.", body))

    doc.build(story)
    print(f"Saved PDF: {out_pdf}")


if __name__ == "__main__":
    build_docx()
    build_pdf()
