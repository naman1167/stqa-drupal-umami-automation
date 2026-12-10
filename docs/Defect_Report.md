# Defect Report — Drupal Umami Demo

| Bug ID | Summary | Module | Steps to Reproduce | Expected Result | Actual Result | Severity | Priority | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **BUG-01** | Contact form does not show inline client-side email validation before submit | Contact | 1. Open `http://umami-demo.ddev.site/en/contact`<br>2. Enter invalid email and click Send | Inline validation message before page reload | Relies on server-side reload validation | Low | P3 | Open |
| **BUG-02** | Language switcher resets active page context when toggling EN ↔ ES on deep links | Localization | 1. Open `/en/articles`<br>2. Click `Español` in header | Equivalent `/es/articles` page opens | Redirects to `/es` homepage | Medium | P2 | Open |
| **BUG-03** | Invalid login does not rate-limit consecutive failed attempts immediately | Authentication | 1. Navigate to `/user/login`<br>2. Submit invalid credentials 3 times | Clear lockout warning after repeated failures | Allows repeated attempts before flood threshold | Medium | P3 | Open |
