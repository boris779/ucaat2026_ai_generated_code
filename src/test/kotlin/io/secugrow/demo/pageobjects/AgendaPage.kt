package io.secugrow.demo.pageobjects

import io.secugrow.demo.driverutil.WebDriverSession
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.support.ui.ExpectedConditions

class AgendaPage(session: WebDriverSession) : MainPage(session) {

    init {
        id = Tabs.AGENDA.id
        expandCollapseContent()
    }

    /**
     * The ETSI page uses Bootstrap 4.0.0 with a hybrid tab + accordion layout.
     * Clicking the desktop nav-tab activates pane-2, but the inner div#collapse-2
     * stays collapsed. Bootstrap manages this via its own JS state machine, so
     * we JS-click the card-header collapse trigger to let Bootstrap run its own
     * collapse('show') animation. We then wait for the "show" CSS class to appear,
     * which signals Bootstrap has finished expanding the panel.
     */
    private fun expandCollapseContent() {
        val js = webDriver as JavascriptExecutor
        js.executeScript(
            "document.querySelector('a[href=\"#collapse-2\"]').click();"
        )
        wdwait.until(
            ExpectedConditions.attributeContains(By.id("collapse-2"), "class", "show")
        )
    }

    /**
     * Returns the text of all <strong> elements inside the expanded agenda pane.
     * These represent session headings and individual talk titles.
     *
     * Uses JavascriptExecutor to read innerText directly from the live DOM,
     * bypassing Selenium's visibility checks. This is necessary because the page
     * contains malformed HTML (a <strong> nested inside another <strong>) at the
     * very end of the agenda, which causes the outer element to have zero rendered
     * height. Selenium's isDisplayed() returns false for it, making any
     * WebDriverWait-based visibility check time out on the entire list.
     */
    @Suppress("UNCHECKED_CAST")
    fun getSessionTitles(): List<String> {
        wdwait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("#collapse-2 strong"))
        )
        val result = (webDriver as JavascriptExecutor).executeScript(
            "return Array.from(document.querySelectorAll('#collapse-2 strong'))" +
            "  .map(el => el.innerText.trim())" +
            "  .filter(t => t.length > 0);"
        )
        return (result as List<*>).map { it.toString() }
    }

    /**
     * Returns all speaker names that appear as clickable bio-popup links
     * inside the expanded agenda pane.
     *
     * Uses JavascriptExecutor for the same reason as getSessionTitles().
     */
    @Suppress("UNCHECKED_CAST")
    fun getSpeakerNamesWithBioLink(): List<String> {
        wdwait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("#collapse-2 a.jcepopup"))
        )
        val result = (webDriver as JavascriptExecutor).executeScript(
            "return Array.from(document.querySelectorAll('#collapse-2 a.jcepopup'))" +
            "  .map(el => el.innerText.trim())" +
            "  .filter(t => t.length > 0);"
        )
        return (result as List<*>).map { it.toString() }
    }

    /**
     * Returns the names of all session chairs listed in the agenda.
     * Session chairs appear in <p> elements containing "Session Chair",
     * linked as bio-popup anchors.
     *
     * Uses JavascriptExecutor for the same reason as getSessionTitles().
     */
    @Suppress("UNCHECKED_CAST")
    fun getSessionChairNames(): List<String> {
        wdwait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("#collapse-2 p"))
        )
        val result = (webDriver as JavascriptExecutor).executeScript(
            "return Array.from(document.querySelectorAll('#collapse-2 p'))" +
            "  .filter(p => p.innerText.includes('Session Chair'))" +
            "  .flatMap(p => Array.from(p.querySelectorAll('a.jcepopup')))" +
            "  .map(el => el.innerText.trim())" +
            "  .filter(t => t.length > 0);"
        )
        return (result as List<*>).map { it.toString() }
    }
}
