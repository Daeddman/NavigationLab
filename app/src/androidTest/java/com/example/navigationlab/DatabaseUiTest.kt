package com.example.navigationlab
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
class DatabaseUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()
    @Test fun addEditDeleteThroughUi() {
        val name = "TestGame${System.nanoTime()}"
        compose.onNodeWithText("Повідомлення").performClick()
        compose.onNodeWithText("Додати гру").performClick()
        compose.onNodeWithTag("record_name").performTextInput(name)
        compose.onNodeWithTag("record_detail").performTextInput("Strategy")
        compose.onNodeWithTag("record_number").performTextInput("4")
        compose.onNodeWithText("Зберегти").performClick()
        compose.waitUntil(10000) { compose.onAllNodesWithText("Гра: $name").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithText("Додати гравця").performClick()
        compose.onNodeWithTag("record_name").performTextInput("Tester")
        compose.onNodeWithTag("record_detail").performTextInput("Scout")
        compose.onNodeWithTag("record_number").performTextInput("2")
        compose.onNodeWithText(name).performScrollTo().performClick()
        compose.onNodeWithText("Зберегти").performClick()
        compose.waitUntil(10000) { compose.onAllNodesWithText("Гравець: Tester").fetchSemanticsNodes().isNotEmpty() }
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Гравець: Tester").assertIsDisplayed()
        compose.onAllNodesWithText("Редагувати")[1].performClick()
        compose.onNodeWithTag("record_name").performTextReplacement("Updated")
        compose.onNodeWithText("Зберегти").performClick()
        compose.waitUntil(10000) { compose.onAllNodesWithText("Гравець: Updated").fetchSemanticsNodes().isNotEmpty() }
        compose.onAllNodesWithText("Видалити")[0].performClick()
        compose.onNodeWithText("Підтвердити").performClick()
        compose.waitUntil(10000) { compose.onAllNodesWithText("Гравець: Updated").fetchSemanticsNodes().isEmpty() }
        compose.onNodeWithText("Гра: $name").assertDoesNotExist()
    }
}
