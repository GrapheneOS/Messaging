package com.android.messaging.data.conversationlist.matcher

import java.text.Normalizer
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

private const val ASCII_LIMIT = 0x80
private const val DECIMAL_RADIX = 10

private val COMBINING_MARKS_REGEX = Regex("\\p{Mn}+")
private val LETTER_FOLDS = mapOf(
    'æ' to "ae",
    'ð' to "d",
    'đ' to "d",
    'ħ' to "h",
    'ı' to "i",
    'ł' to "l",
    'ø' to "o",
    'œ' to "oe",
    'ß' to "ss",
    'ŧ' to "t",
    'þ' to "th",
    'ς' to "σ",
)

/**
 * Text lowercased, stripped of accents and with letters and digits brought to their plain forms
 * for matching, which remembers where each of its characters came from so matches can be
 * highlighted in the original text.
 */
internal class FoldedText(
    val text: String,
    private val sourceStarts: IntArray?,
    private val sourceLength: Int,
) {

    fun findSourceRanges(
        terms: List<String>,
        digitTerms: List<String> = emptyList(),
        prefersWordStarts: Boolean = false,
    ): ImmutableList<IntRange> {
        val textRanges = terms.flatMap { term ->
            findOccurrences(
                term = term,
                prefersWordStarts = prefersWordStarts,
            )
        }
        val ranges = (textRanges + digitTerms.flatMap(::findDigitOccurrences))
            .sortedBy(IntRange::first)

        return mergeRanges(ranges)
            .map(::toSourceRange)
            .toImmutableList()
    }

    private fun findOccurrences(
        term: String,
        prefersWordStarts: Boolean,
    ): List<IntRange> {
        val occurrences = buildList {
            var start = text.indexOf(term)

            while (start >= 0) {
                add(start until start + term.length)
                start = text.indexOf(term, startIndex = start + term.length)
            }
        }

        if (!prefersWordStarts) {
            return occurrences
        }

        return occurrences
            .filter { range -> isWordStart(index = range.first) }
            .ifEmpty { occurrences }
    }

    private fun findDigitOccurrences(digits: String): List<IntRange> {
        val digitIndices = text.indices.filter { index -> isAsciiDigit(text[index]) }
        val textDigits = text.digits()

        return buildList {
            var start = textDigits.indexOf(digits)

            while (start >= 0) {
                add(digitIndices[start]..digitIndices[start + digits.length - 1])
                start = textDigits.indexOf(digits, startIndex = start + digits.length)
            }
        }
    }

    private fun isWordStart(index: Int): Boolean {
        return index == 0 ||
            startsToken(codePoint = text.codePointAt(index), previous = text.codePointBefore(index))
    }

    private fun mergeRanges(sortedRanges: List<IntRange>): List<IntRange> {
        val merged = ArrayList<IntRange>(sortedRanges.size)

        sortedRanges.forEach { range ->
            val last = merged.lastOrNull()

            when {
                last != null && range.first <= last.last + 1 -> {
                    merged[merged.lastIndex] = last.first..maxOf(last.last, range.last)
                }

                else -> merged.add(range)
            }
        }

        return merged
    }

    private fun toSourceRange(range: IntRange): IntRange {
        val starts = sourceStarts ?: return range

        val start = starts[range.first]

        // Ending just before the next folded character's source keeps any combining marks
        // that trail the last matched character inside the range
        val end = when {
            range.last + 1 < starts.size -> starts[range.last + 1] - 1
            else -> sourceLength - 1
        }

        return start..maxOf(start, end)
    }
}

internal fun foldText(text: String): FoldedText {
    if (text.all { char -> char.code < ASCII_LIMIT }) {
        return FoldedText(
            text = text.lowercase(),
            sourceStarts = null,
            sourceLength = text.length,
        )
    }

    val folded = StringBuilder(text.length)
    val sourceStarts = ArrayList<Int>(text.length)
    var index = 0

    // Folding each code point on its own keeps track of where every folded character came
    // from, so matches can be highlighted in the original text
    while (index < text.length) {
        val codePoint = text.codePointAt(index)
        val charCount = Character.charCount(codePoint)

        when {
            codePoint < ASCII_LIMIT -> {
                folded.append(codePoint.toChar().lowercaseChar())
                sourceStarts.add(index)
            }

            else -> {
                foldCodePoint(codePoint).forEach { char ->
                    folded.append(char)
                    sourceStarts.add(index)
                }
            }
        }

        index += charCount
    }

    return FoldedText(
        text = folded.toString(),
        sourceStarts = sourceStarts.toIntArray(),
        sourceLength = text.length,
    )
}

private fun foldCodePoint(codePoint: Int): String {
    val digit = Character.digit(codePoint, DECIMAL_RADIX)

    if (digit >= 0) {
        return digit.digitToChar().toString()
    }

    return Normalizer
        .normalize(String(Character.toChars(codePoint)), Normalizer.Form.NFKD)
        .replace(COMBINING_MARKS_REGEX, "")
        .lowercase()
        .map { char -> LETTER_FOLDS[char] ?: char.toString() }
        .joinToString(separator = "")
}

internal fun isAsciiDigit(char: Char): Boolean {
    return char in '0'..'9'
}

internal fun String.digits(): String {
    return filter(::isAsciiDigit)
}
