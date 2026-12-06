package iscteiul.ista.blackbattleship.selenide;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory07Page;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide acceptance test for US07 opponent-board visualization.
 */
class UserStory07SelenideTest {

    /**
     * Configures a visible browser and enables Allure's Selenide event listener.
     */
    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1296x688";
        Configuration.timeout = 30_000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    /**
     * Closes the Selenide-managed browser after the acceptance test.
     */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    /**
     * Verifies that the opponent's complete board is visible with its UI label.
     */
    @Test
    @DisplayName("US07 displays the opponent's board during a robot game (Selenide)")
    void displaysOpponentBoard() {
        UserStory07Page page = page(UserStory07Page.class);
        page.startGame();

        assertTrue(page.isOpponentBoardDisplayed(),
                "The opponent's board panel should be visible.");
        assertEquals(100, page.getOpponentBoardCellCount(),
                "The opponent's board should display a 10 by 10 grid.");
        assertEquals("Your boats", page.getPlayerBoardHeading(),
                "The player's own board should remain identifiable.");
        assertTrue(Set.of("Attack your opponent!", "Your opponent's boats")
                        .contains(page.getOpponentBoardHeading()),
                "The opponent board should display the active attack or waiting label.");
    }
}
