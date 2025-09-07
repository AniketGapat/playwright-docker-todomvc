package com.serenitydojo.playwright.todomvc;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.serenitydojo.playwright.fixtures.ChromeHeadlessOptions;
import com.serenitydojo.playwright.todomvc.pageobjects.TodoMvcAppPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


@DisplayName("Adding and deleting todo items to the list")
@Feature("Adding and deleting todo items to the list")
@UsePlaywright(ChromeHeadlessOptions.class)
class AddingAndDeletingTodoItemsTest {

    TodoMvcAppPage todoMvcApp;

    @BeforeEach
    void openApp(Page page) {
        todoMvcApp = new TodoMvcAppPage(page);
        todoMvcApp.open();
    }

    @Story("When the application starts")
    @DisplayName("When the application starts")
    @Nested
    class WhenTheApplicationStarts {
        @DisplayName("The list should be empty")
        @Test
        void the_list_should_initially_be_empty(Page page) {
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).isEmpty();
        }

        @DisplayName("The user should be prompted to enter a todo item")
        @Test
        void the_user_should_be_prompted_to_enter_a_value() {
            // 1) Verify that the input field is visible
            assertThat(todoMvcApp.todoField()).isVisible();
            // 2) Verify that the placeholder text is "What needs to be done?"
            assertThat(todoMvcApp.todoField()).hasAttribute("placeholder", "What needs to be done?");
        }
    }

    @Story("When we want to add item to the list")
    @DisplayName("When we want to add item to the list")
    @Nested
    class WhenAddingItems {

        @DisplayName("We can add a single item")
        @Test
        void addingASingleItem() {
            // 1) Add a single todo item "Feed the cat"
            todoMvcApp.addItems("Feed the cat");
            // 2) Verify that the list contains exactly "Feed the cat"
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Feed the cat");
        }

        @DisplayName("We can add multiple items")
        @Test
        void addingSeveralItem() {
            // TODO: Implement me
            // 1) Add multiple items "Feed the cat" and "Walk the dog"
            todoMvcApp.addItems("Feed the cat");
            todoMvcApp.addItems("Walk the dog");
            // 2) Verify that the list contains exactly "Feed the cat" and "Walk the dog"
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Feed the cat", "Walk the dog");
        }

        @DisplayName("We can't add an empty item")
        @Test
        void addingAnEmptyItem() {
            // TODO: Implement me
            // 1) Add a valid item "Feed the cat"
            todoMvcApp.addItems("Feed the cat");
            // 2) Attempt to add an empty item
            todoMvcApp.addItems("");
            // 3) Verify that the list contains only "Feed the cat"
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Feed the cat");
        }

        @DisplayName("We can add duplicate items")
        @Test
        void addingDuplicateItem() {
            // TODO: Implement me
            // 1) Add items "Feed the cat", "Walk the dog", and "Feed the cat" again
            todoMvcApp.addItems("Feed the cat");
            todoMvcApp.addItems("Walk the dog");
            todoMvcApp.addItems("Feed the cat");
            // 2) Verify that the list contains duplicates in the order they were added
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Feed the cat", "Walk the dog", "Feed the cat");
        }

        @DisplayName("We can add items with non-English characters")
        @ParameterizedTest
        @CsvSource({"Alimenta al gato",  // Spanish: Feed the cat'
        "Nourris le chat", // French: Feed the cat
        "Füttere die Katze", // German: Feed the cat
        "Dai da mangiare al gatto", // Italian: Feed the cat
        "猫に餌をあげてください"   // Japanese: Feed the cat
        })
        void addingNonEnglishItems(String itemName) {
            // TODO: Implement me
            // 1) Add items in various languages (e.g., "Feed the cat", "喂猫", "إطعام القط")
            todoMvcApp.addItems(itemName);
            // 2) Verify that each item appears in the list as added
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly(itemName);
        }
    }

    @Story("When we want to delete item in the list")
    @DisplayName("When we want to delete item in the list")
    @Nested
    class WhenDeletingItems {

        @BeforeEach
        public void addSomeItems() {
            todoMvcApp.addItems("Feed the cat");
            todoMvcApp.addItems("Walk the dog");
            todoMvcApp.addItems("Buy some milk");
        }
        @DisplayName("We can delete an item in the middle of the list")
        @Test
        void deletingAnItemInTheMiddleOfTheList() {
            todoMvcApp.deleteItem("Walk the dog");
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Feed the cat", "Buy some milk");
        }

        @DisplayName("We can delete an item at the end of the list")
        @Test
        void deletingAnItemAtTheEndOfTheList() {
            todoMvcApp.deleteItem("Buy some milk");
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Feed the cat", "Walk the dog");
        }

        @DisplayName("We can delete an item at the start of the list")
        @Test
        void deletingAnItemAtTheStartOfTheList() {
            todoMvcApp.deleteItem("Feed the cat");
            Assertions.assertThat(todoMvcApp.todoItemsDisplayed()).containsExactly("Walk the dog", "Buy some milk");
        }
    }
}
