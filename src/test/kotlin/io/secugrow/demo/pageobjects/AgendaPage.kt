package io.secugrow.demo.pageobjects

import io.secugrow.demo.driverutil.WebDriverSession
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions

class AgendaPage(session: WebDriverSession) : MainPage(session) {

    init {
        id = Tabs.AGENDA.id
        expandCollapseContent()
    }

    /**
     * On desktop, clicking the Agenda nav-tab makes pane-2 active but the inner
     * div#collapse-2 remains collapsed (Bootstrap class="collapse", i.e. display:none).
     * We use JavaScript to add the Bootstrap "show" class so the content becomes
     * visible and element.getText() returns the actual text.
     */
    private fun expandCollapseContent() {
        (webDriver as JavascriptExecutor).executeScript(
            "var el = document.getElementById('collapse-2');" +
            "if (el && !el.classList.contains('show')) { el.classList.add('show'); }"
        )
        wdwait.until(ExpectedConditions.visibilityOfElementLocated(By.id("collapse-2")))
    }

    /**
     * Returns the text of all <strong> elements inside the agenda pane –
     * these represent session titles and talk titles.
     */
    fun getSessionTitles(): List<String> {
        return wdwait.until(
            ExpectedConditions.visibilityOfNestedElementsLocatedBy(
                By.id("collapse-2"),
                By.tagName("strong")
            )
        ).map { it.text.trim() }.filter { it.isNotBlank() }
    }

    /**
     * Returns all speaker names that appear as clickable bio-popup links
     * anywhere inside the agenda pane.
     */
    fun getSpeakerNamesWithBioLink(): List<String> {
        return wdwait.until(
            ExpectedConditions.visibilityOfNestedElementsLocatedBy(
                By.id("collapse-2"),
                By.cssSelector("a.jcepopup")
            )
        ).map { it.text.trim() }.filter { it.isNotBlank() }
    }

    /**
     * Returns the names of all session chairs listed in the agenda.
     * Session chairs appear in <p> elements that contain "Session Chair",
     * linked as bio-popup anchors.
     */
    fun getSessionChairNames(): List<String> {
        val paragraphs = wdwait.until(
            ExpectedConditions.visibilityOfNestedElementsLocatedBy(
                By.id("collapse-2"),
                By.tagName("p")
            )
        )
        return paragraphs
            .filter { it.text.contains("Session Chair", ignoreCase = true) }
            .flatMap { p ->
                p.findElements(By.cssSelector("a.jcepopup"))
                    .map { it.text.trim() }
            }
    }
}
