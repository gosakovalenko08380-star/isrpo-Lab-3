package com.GogiSun.youtube

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages
import java.awt.Desktop
import java.net.URLEncoder
import java.net.URI

class SearchYoutubeAction : AnAction("Search in YouTube") {

    override fun actionPerformed(e: AnActionEvent) {
        val editor = e.getData(com.intellij.openapi.actionSystem.CommonDataKeys.EDITOR) ?: return
        val selection = editor.selectionModel.selectedText

        if (selection.isNullOrBlank()) {
            Messages.showInfoMessage("Сначала выделите текст.", "Поиск на YouTube")
            return
        }

        val query = URLEncoder.encode(selection, Charsets.UTF_8)
        val url = "https://www.youtube.com/results?search_query=$query"

        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(URI(url))
        } else {
            Messages.showErrorDialog("Невозможно открыть браузер.", "Ошибка")
        }
    }
}
