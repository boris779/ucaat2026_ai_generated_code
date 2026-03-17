# UCAAT 2026 – Test Automation Suite

Selenium/Cucumber test automation suite for the
[ETSI UCAAT 2026](https://www.etsi.org/events/2540-2026-04-12th-ucaat-user-conference-on-advanced-automated-testing)
conference page.

Generated from the [SeCuGrow Kotlin archetype](https://github.com/secugrow/kotlin-archetype).

---

## What is tested?

| Scenario        | Description |
|-----------------|-------------|
| **UCAAT26-01**  | Navigate to the **Agenda** tab and verify key sessions are listed, the Boris Wrubel talk *"When AI joins the test team: Experiences from selenium-based automation"* is visible, and Boris Wrubel is listed as session chair. |
| **UCAAT26-02**  | Navigate to the **Agenda** tab and verify Boris Wrubel has a clickable biography popup link. |

---

## Run the tests

### Prerequisites
- Java 21+
- Maven 3.8+
- Chrome or Firefox with matching WebDriver on `PATH`

### From IntelliJ IDEA
Use the provided run configurations in `src/test/resources/runConfig/`:
- `chrome.run.xml`
- `firefox.run.xml`

### From the command line
```bash
mvn test -Dbrowser=chrome \
  -DbaseUrl="https://www.etsi.org/events/2540-2026-04-12th-ucaat-user-conference-on-advanced-automated-testing"
```

### Maven archetype used
```bash
mvn archetype:generate \
  -DarchetypeArtifactId=secugrow-kotlin-archetype \
  -DarchetypeGroupId=io.secugrow \
  -DarchetypeVersion=1.10.0-SNAPSHOT \
  -DgroupId=io.secugrow.demo \
  -DartifactId=ucaat_2026 \
  -DinteractiveMode=false \
  -Da11y=false
```
