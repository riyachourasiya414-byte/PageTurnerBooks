# PageTurnerBooks

Selenium + TestNG + Maven project (Page Object Model) for an online bookstore & library.

## Folder structure
```
PageTurnerBooks
├── docs/                         project documentation
├── src/main/java/com/pageturner
│   ├── config/TestConfig.java    waits + demo site address
│   └── pages/                    BasePage, HomePage, CalculatorPage, ContactPage
├── src/test/java/com/pageturner
│   ├── base/BaseTest.java        opens / closes Chrome
│   └── tests/                    Navigation, TextAndButton, ClickAndKeys,
│                                 CheckboxAndRadio, ManageAndWindow
├── src/test/resources/           demo website (site/index.html) + checkbox-demo.html
├── pom.xml
├── README.md
└── testng.xml
```

## Run
Needs JDK 17+, Maven and Google Chrome.

- Eclipse: File > Import > Maven > Existing Maven Projects, then right-click `testng.xml` > Run As > TestNG Suite
- Command line: `mvn clean test`

Expected result: `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.
