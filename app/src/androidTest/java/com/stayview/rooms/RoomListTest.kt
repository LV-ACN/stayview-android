package com.stayview.rooms

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import com.stayview.MainActivity
import org.junit.Rule
import org.junit.Test

/** V1 listing. Do not break these cases. V2 scenarios go in RoomListV2Test.kt. */
class RoomListTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun v1Listing_showsHeadingAndCards() {
        rule.onNodeWithText("Our Rooms & Suites").assertIsDisplayed()
        rule.onNodeWithTag("roomCard_r1").assertIsDisplayed()
    }
}
