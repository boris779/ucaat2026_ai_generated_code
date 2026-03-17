package io.secugrow.demo.pageobjects

enum class PageUrls(val subUrl: String) {
    HOME("/");

    fun getFullUrl(baseUrl: String): String {
        return baseUrl + subUrl
    }
}

enum class Tabs(val id: Int, val title: String) {
    ABOUT(1, "About"),
    AGENDA(2, "Agenda")
}
