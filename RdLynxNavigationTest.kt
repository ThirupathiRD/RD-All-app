package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import com.example.ui.RdLynxApp
import com.example.ui.RdLynxViewModel
import com.example.ui.theme.RdLynxTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RdLynxNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun launchApp() {
        val viewModel = RdLynxViewModel()
        composeTestRule.setContent {
            RdLynxTheme {
                RdLynxApp(viewModel = viewModel)
            }
        }
        composeTestRule.waitForIdle()
    }

    @Test
    fun homeScreen_displaysBrandingAndNavigatesToAllFourSections() {
        launchApp()

        composeTestRule.onNodeWithTag("home_screen").assertIsDisplayed()
        composeTestRule.onNodeWithText("RD LYNX ALL-IN-ONE").assertIsDisplayed()

        // Navigate to Voice Studio via Home card
        composeTestRule.onNodeWithTag("card_voice_studio").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("voice_studio_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("back_to_home_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("home_screen").assertIsDisplayed()

        // Navigate to Gaming Hub via Home card
        composeTestRule.onNodeWithTag("card_gaming_hub").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("gaming_hub_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("back_to_home_button").performClick()
        composeTestRule.waitForIdle()

        // Navigate to Media Studio via Home card
        composeTestRule.onNodeWithTag("card_media_studio").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("media_studio_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("back_to_home_button").performClick()
        composeTestRule.waitForIdle()

        // Navigate to Developer Hub via Home card
        composeTestRule.onNodeWithTag("card_developer_hub").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("developer_hub_screen").assertIsDisplayed()
    }

    @Test
    fun bottomNavigation_switchesSectionsAndUpdatesSampleInteractions() {
        launchApp()

        // Voice Studio sample toggle
        composeTestRule.onNodeWithTag("nav_voice_studio").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("voice_studio_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("voice_preview_toggle_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("PREVIEW ON").assertIsDisplayed()

        // Gaming Hub mode switch
        composeTestRule.onNodeWithTag("nav_gaming_hub").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("gaming_hub_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("gaming_mode_ultra").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("7 ms").assertIsDisplayed()

        // Media Studio category filter
        composeTestRule.onNodeWithTag("nav_media_studio").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("media_studio_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("media_filter_audio").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("media_studio_list")
            .performScrollToNode(hasText("Midnight Synth Stem"))
        composeTestRule.onNodeWithText("Midnight Synth Stem").assertIsDisplayed()

        // Developer Hub snippet chip
        composeTestRule.onNodeWithTag("nav_developer_hub").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("developer_hub_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("dev_snippet_chip_sn_2").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("enableEdgeToEdge()", substring = true).assertIsDisplayed()

        // Return Home via navigation bar
        composeTestRule.onNodeWithTag("nav_home").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("home_screen").assertIsDisplayed()
    }
}
