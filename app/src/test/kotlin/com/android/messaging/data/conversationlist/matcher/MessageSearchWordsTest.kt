package com.android.messaging.data.conversationlist.matcher

import org.junit.Assert.assertEquals
import org.junit.Test

internal class MessageSearchWordsTest {

    @Test
    fun messageSearchWords_foldsTheTextAndSplitsItBetweenWords() {
        assertEquals(
            listOf("cafe", "lodz", "4", "5"),
            messageSearchWords(text = "Café, ŁÓDŹ! 4-5"),
        )
    }

    @Test
    fun messageSearchWords_spacingMarks_stayInTheirWords() {
        assertEquals(listOf("कार"), messageSearchWords(text = "कार"))
    }

    @Test
    fun messageIndexTokens_scriptsWrittenWithoutSpaces_giveEveryCharacterItsOwnToken() {
        assertEquals(listOf("東", "京", "タ", "ワ", "ー"), messageIndexTokens(word = "東京タワー"))
    }

    @Test
    fun messageIndexTokens_lettersAroundCharactersOfThoseScripts_stayTogether() {
        assertEquals(listOf("abc", "東", "京", "def"), messageIndexTokens(word = "abc東京def"))
    }

    @Test
    fun messageIndexTokens_marks_stayWithTheCharacterBeforeThem() {
        assertEquals(listOf("ကာ", "က"), messageIndexTokens(word = "ကာက"))
        assertEquals(listOf("कार"), messageIndexTokens(word = "कार"))
    }

    @Test
    fun messageIndexTokens_noCharacters_giveNoTokens() {
        assertEquals(emptyList<String>(), messageIndexTokens(word = ""))
    }

    @Test
    fun messageIndexText_joinsTheTokensOfEveryWordWithSpaces() {
        assertEquals("明 日 cafe", messageIndexText(text = "明日 — Café!"))
    }
}
