package com.android.messaging.data.conversationlist.matcher

private val WORD_REGEX = Regex("""[\p{L}\p{N}\p{M}]+""")

private val UNSPACED_SCRIPTS = setOf(
    Character.UnicodeScript.HAN,
    Character.UnicodeScript.HIRAGANA,
    Character.UnicodeScript.KATAKANA,
    Character.UnicodeScript.THAI,
    Character.UnicodeScript.LAO,
    Character.UnicodeScript.KHMER,
    Character.UnicodeScript.MYANMAR,
)

private val NUMBER_TYPES = setOf(
    Character.DECIMAL_DIGIT_NUMBER.toInt(),
    Character.LETTER_NUMBER.toInt(),
    Character.OTHER_NUMBER.toInt(),
)

private val MARK_TYPES = setOf(
    Character.NON_SPACING_MARK.toInt(),
    Character.COMBINING_SPACING_MARK.toInt(),
    Character.ENCLOSING_MARK.toInt(),
)

internal fun messageSearchWords(text: String): List<String> {
    return WORD_REGEX
        .findAll(foldText(text).text)
        .map(MatchResult::value)
        .toList()
}

internal fun messageIndexText(text: String): String {
    return messageSearchWords(text)
        .flatMap(::messageIndexTokens)
        .joinToString(separator = " ")
}

internal fun messageIndexTokens(word: String): List<String> {
    return buildList {
        val token = StringBuilder()
        var previous: Int? = null
        var index = 0

        while (index < word.length) {
            val codePoint = word.codePointAt(index)

            if (previous != null && startsToken(codePoint = codePoint, previous = previous)) {
                add(token.toString())
                token.clear()
            }

            token.appendCodePoint(codePoint)
            previous = codePoint
            index += Character.charCount(codePoint)
        }

        if (token.isNotEmpty()) {
            add(token.toString())
        }
    }
}

internal fun startsToken(codePoint: Int, previous: Int): Boolean {
    return when {
        !isWordCharacter(previous) -> true

        isMark(codePoint) -> false

        else -> isUnspacedScript(codePoint) || isUnspacedScript(previous)
    }
}

private fun isWordCharacter(codePoint: Int): Boolean {
    return Character.isLetter(codePoint) ||
        Character.getType(codePoint) in NUMBER_TYPES ||
        isMark(codePoint)
}

private fun isMark(codePoint: Int): Boolean {
    return Character.getType(codePoint) in MARK_TYPES
}

private fun isUnspacedScript(codePoint: Int): Boolean {
    return Character.UnicodeScript.of(codePoint) in UNSPACED_SCRIPTS
}
