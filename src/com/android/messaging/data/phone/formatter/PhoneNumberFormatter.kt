package com.android.messaging.data.phone.formatter

import com.android.messaging.util.PhoneUtils
import com.google.i18n.phonenumbers.NumberParseException
import com.google.i18n.phonenumbers.PhoneNumberUtil
import com.google.i18n.phonenumbers.PhoneNumberUtil.MatchType
import com.google.i18n.phonenumbers.Phonenumber.PhoneNumber
import javax.inject.Inject

internal interface PhoneNumberFormatter {
    fun formatForDisplay(number: String): String
    fun formatForDisplayUsingSimCountry(number: String): String
    fun formatNormalizedUsingSimCountry(number: String): String
    fun getCanonicalForEnteredNumber(number: String): String
    fun getCanonicalForEnteredNumber(number: String, countryCandidates: List<String>): String
    fun countryCandidates(): List<String>

    /** The returned check compares any number with [number], which is parsed only once. */
    fun sameNumberMatcher(number: String, country: String): (String) -> Boolean
}

internal class PhoneNumberFormatterImpl @Inject constructor(
    private val phoneUtils: PhoneUtils,
) : PhoneNumberFormatter {

    override fun formatForDisplay(number: String): String {
        return phoneUtils.formatForDisplay(number)
    }

    override fun formatForDisplayUsingSimCountry(number: String): String {
        return phoneUtils.formatForDisplayUsingSimCountry(number).orEmpty()
    }

    override fun formatNormalizedUsingSimCountry(number: String): String {
        return phoneUtils.formatNormalizedDestinationUsingSimCountry(number).orEmpty()
    }

    override fun getCanonicalForEnteredNumber(number: String): String {
        return phoneUtils.getCanonicalForEnteredPhoneNumber(number)
    }

    override fun getCanonicalForEnteredNumber(
        number: String,
        countryCandidates: List<String>,
    ): String {
        return phoneUtils.getCanonicalForEnteredPhoneNumber(number, countryCandidates)
    }

    override fun countryCandidates(): List<String> {
        return phoneUtils.apply { warmUp() }.countryCandidatesForEnteredPhoneNumber
    }

    override fun sameNumberMatcher(number: String, country: String): (String) -> Boolean {
        val phoneNumberUtil = PhoneNumberUtil.getInstance()
        val parsedNumber = phoneNumberUtil.parseOrNull(number = number, country = country)

        return { otherNumber ->
            parsedNumber != null &&
                phoneNumberUtil.isSameNumber(
                    number = parsedNumber,
                    otherNumber = otherNumber,
                    country = country,
                )
        }
    }

    private fun PhoneNumberUtil.isSameNumber(
        number: PhoneNumber,
        otherNumber: String,
        country: String,
    ): Boolean {
        val parsedOtherNumber = parseOrNull(number = otherNumber, country = country)

        return parsedOtherNumber != null &&
            isNumberMatch(number, parsedOtherNumber) == MatchType.EXACT_MATCH
    }

    private fun PhoneNumberUtil.parseOrNull(number: String, country: String): PhoneNumber? {
        return try {
            parse(number, country)
        } catch (_: NumberParseException) {
            null
        }
    }
}
