@all
Feature: [ucaat_2026] UCAAT 2026 Conference Page Tests

  @boris
  Scenario: UCAAT26-01 [ucaat_2026]
    Given the start page is loaded
    When switching to the agenda tab
    Then the agenda should contain session "SESSION 1 - Generative AI & LLMs for Test Creation"
    And the agenda should contain session "SESSION 5 - AI-enhanced test automation frameworks"
    And the agenda should contain talk "When AI joins the test team: Experiences from selenium-based automation"
    And "Boris Wrubel" should be listed as session chair in the agenda

  @boris
  Scenario: UCAAT26-02 [ucaat_2026]
    Given the start page is loaded
    When switching to the agenda tab
    Then "Boris Wrubel" should have a biography link in the agenda
