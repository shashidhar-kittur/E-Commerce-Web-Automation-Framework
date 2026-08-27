# E-Commerce Web Automation Framework

A maintainable UI automation framework for the public [Practice Software Testing Toolshop](https://practicesoftwaretesting.com/) demo. It exercises customer login, product search, cart management, and the signed-in checkout flow using Selenium, TestNG, Maven, and the Page Object Model.

## What is covered

| Workflow | Validation |
| --- | --- |
| Login | Demo customer reaches the account page |
| Search | Exact product search returns the expected item |
| Cart | Product title, quantity, and total are displayed |
| Checkout | Signed-in customer enters billing details and selects payment; confirmation becomes enabled |

The checkout test deliberately stops before placing the demo order, keeping repeat runs idempotent.

## Framework highlights

- Page objects separate UI behavior from TestNG assertions.
- Explicit waits synchronize against meaningful application state; implicit waits are disabled.
- Thread-local driver lifecycle is ready for future parallel execution.
- Chrome and Firefox are supported through Selenium Manager.
- Browser, headless mode, URL, wait duration, and demo credentials are configurable.
- Failed tests save timestamped screenshots under `reports/screenshots/`.
- TestNG/Surefire generates an HTML report at `target/surefire-reports/index.html`.
- GitHub Actions runs the suite in headless Chrome and uploads reports on every run.

## Project structure

```text
src/main/java/com/ecommerce/
├── config/       # Property loading and system-property overrides
├── driver/       # WebDriver creation and cleanup
├── models/       # Checkout test data
└── pages/        # Reusable page objects and explicit waits

src/test/java/com/ecommerce/
├── listeners/    # Failure screenshot listener
└── tests/        # Login, search, cart, and checkout tests
```

## Prerequisites

- Java 21 or newer
- Chrome or Firefox

Maven does not need to be installed. The checked-in Maven Wrapper downloads the pinned Maven version on first use, while Selenium Manager resolves the matching browser driver.

## Run the tests

Windows:

```powershell
.\mvnw.cmd clean test
```

macOS/Linux:

```bash
./mvnw clean test
```

Run with a visible browser:

```powershell
.\mvnw.cmd test -Dheadless=false
```

Run in Firefox:

```powershell
.\mvnw.cmd test -Dbrowser=firefox
```

Any value in `src/test/resources/config.properties` can be overridden with a matching `-Dkey=value` system property.

## Test design

Tests start with a fresh browser to avoid shared state. The public customer credentials belong to the Toolshop demo and are stored in the test configuration. Checkout uses test-only address data and stops before the final order submission.

The suite currently contains four tests:

- `LoginTest.customerCanLogin`
- `ProductSearchCartTest.shopperCanSearchForAProduct`
- `ProductSearchCartTest.shopperCanAddProductToCart`
- `CheckoutTest.customerCanReachOrderConfirmation`

## Reports and debugging

After a run, open `target/surefire-reports/index.html` for the TestNG HTML report. When a test fails, its screenshot is written to `reports/screenshots/<test-name>-<timestamp>.png` and the absolute path is attached to the TestNG result as `failureScreenshot`.

