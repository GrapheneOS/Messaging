package com.android.messaging.testutil

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle

internal fun SemanticsNodeInteractionsProvider.textStyleOf(text: String): TextStyle {
    val layoutResults = mutableListOf<TextLayoutResult>()

    onNodeWithText(text = text, useUnmergedTree = true)
        .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { getLayoutResult ->
            getLayoutResult(layoutResults)
        }

    return layoutResults.single().layoutInput.style
}
