package io.secugrow.demo.pageobjects

import io.secugrow.demo.driverutil.WebDriverSession
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions

class AgendaPage(session: WebDriverSession) : MainPage(session) {

    init {
        id = Tabs.AGENDA.id
    }

    private fun getAgendaPane(): WebElement {
        return wdwait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("pane-$id"))
        )
    }

    /**
     * Returns text of all <strong> elements inside the agenda pane –
     * these represent session titles and talk titles.
     */
    fun getSessionTitles(): List<String> {
        return wdwait.until(
            ExpectedConditions.presenceOfNestedElementsLocatedBy(
                By.id("pane-$id"),
                By.tagName("strong")
            )
        ).map { it.text.trim() }
    }

    /**
     * Returns the text of every named anchor/link in the agenda pane –
     * these are speaker names (shown as clickable biography popup links).
     */
    fun getSpeakerLinks(): List<WebElement> {
        return wdwait.until(
            ExpectedConditions.presenceOfNestedElementsLocatedBy(
                By.id("pane-$id"),
                By.cssSelector("a.jcepopup")
            )
        )
    }

    /**
     * Returns all speaker names that appear as clickable bio-popup links
     * anywhere inside the agenda pane.
     */
    fun getSpeakerNamesWithBioLink(): List<String> {
        return getSpeakerLinks().map { it.text.trim() }
    }

    /**
     * Checks whether a speaker appears as session chair in the agenda.
     * Session chairs are listed in <p> elements following a SESSION heading.
     */
    fun getSessionChairNames(): List<String> {
        val paragraphs = wdwait.until(
            ExpectedConditions.presenceOfNestedElementsLocatedBy(
                By.id("pane-$id"),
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
