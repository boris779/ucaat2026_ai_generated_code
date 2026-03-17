package io.secugrow.demo.stepdefinitions

import io.secugrow.demo.pageobjects.AgendaPage
import org.assertj.core.api.Assertions.assertThat

class AgendaSteps(testDataContainer: TestDataContainer) : AbstractStepDefs(testDataContainer) {

    init {

        Then("the agenda should contain session {string}") { sessionTitle: String ->
            val sessionTitles = getPage(AgendaPage::class).getSessionTitles()
            assertThat(sessionTitles)
                .`as`("Expected session title '$sessionTitle' to be present in the agenda")
                .anyMatch { it.contains(sessionTitle, ignoreCase = true) }
        }

        Then("the agenda should contain talk {string}") { talkTitle: String ->
            val sessionTitles = getPage(AgendaPage::class).getSessionTitles()
            assertThat(sessionTitles)
                .`as`("Expected talk title '$talkTitle' to be present in the agenda")
                .anyMatch { it.contains(talkTitle, ignoreCase = true) }
        }

        Then("{string} should be listed as session chair in the agenda") { speakerName: String ->
            val chairs = getPage(AgendaPage::class).getSessionChairNames()
            assertThat(chairs)
                .`as`("Expected '$speakerName' to be listed as session chair in the agenda")
                .anyMatch { it.contains(speakerName, ignoreCase = true) }
        }

        Then("{string} should have a biography link in the agenda") { speakerName: String ->
            val speakersWithBio = getPage(AgendaPage::class).getSpeakerNamesWithBioLink()
            assertThat(speakersWithBio)
                .`as`("Expected '$speakerName' to have a biography popup link in the agenda")
                .anyMatch { it.contains(speakerName, ignoreCase = true) }
        }
    }
}
