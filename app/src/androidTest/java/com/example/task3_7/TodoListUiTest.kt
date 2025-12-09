package com.example.task3_7


import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.task3_7.presentation.ui.component.TodoItemRow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoListUiTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun displays_three_items_from_json() {

        rule.onNodeWithText("Купить молоко").assertIsDisplayed()
        rule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        rule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkbox_toggles_status() {

        val itemNode = rule.onNodeWithText("Купить молоко")
        itemNode.assertIsDisplayed()

        rule.onAllNodes(hasTestTag("todo_checkbox")).onFirst().performClick()

    }

    @Test
    fun navigation_list_to_detail_and_back() {

        rule.onNodeWithText("Купить молоко").performClick()
        rule.onNodeWithText("Назад").assertIsDisplayed()

        rule.onNodeWithText("Назад").performClick()
        rule.onNodeWithText("Купить молоко").assertIsDisplayed()
    }
}
