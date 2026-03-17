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
     * The ETSI page uses a Bootstrap 4 hybrid tab+accordion pattern.
     * Clicking the desktop nav-tab activates pane-2, but the inner
     * div#collapse-2 stays collapsed (Bootstrap manages it via its own JS
     * state machine — simply adding the "show" CSS class is not enough).
     *
     * The only reliable trigger is to JS-click the card-header collapse anchor
     * (href="#collapse-2"), which lets Bootstrap 4 run its own collapse('show')
     * transition. A JS click is used because the trigger may not be visible /
     * interactable on desktop viewports (it is a mobile-style accordion header).
     *
     * We then wait for Bootstrap to finish: the div loses the "collapsing"
     * transition class and gains the "show" class.
     *
     * jQuery is loaded in noConflict mode on this page, so the Bootstrap
     * jQuery plugin is available as jQuery('#collapse-2').collapse('show')
     * as a fallback if the click approach fails.
     */
    private fun expandCollapseContent() {
        val js = webDriver as JavascriptExecutor

        // Let Bootstrap handle its own state machine via its registered click handler
        js.executeScript(
            "document.querySelector('a[href=\"#collapse-2\"]').click();"
        )

        // Wait until Bootstrap finishes: "collapsing" transition class is gone
        // and the "show" class is present — meaning display:block and full height
        wdwait.until(
            ExpectedConditions.attributeContains(By.id("collapse-2"), "class", "show")
        )
    }

    /**
     * Returns the text of all <strong> elements inside the expanded agenda pane.
     * These represent session headings and individual talk titles.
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
     * inside the expanded agenda pane.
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
     * Session chairs appear in <p> elements containing "Session Chair",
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
