package iscteiul.ista.blackbattleship.selenide;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory22Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide acceptance test for US22 choosing a robot opponent.
 */
class UserStory22SelenideTest {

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
     * Verifies the robot-selection flow starts a match with an identified opponent.
     */
    @Test
    @DisplayName("US22 starts a robot match and displays its opponent (Selenide)")
    void startsRobotMatchAndIdentifiesOpponent() {
        UserStory22Page page = page(UserStory22Page.class);
        page.startRobotMatch();

        assertTrue(page.isOpponentBoardDisplayed(),
                "The match should display the opponent's board.");
        assertEquals(100, page.getOpponentBoardCellCount(),
                "The match should display the opponent's 10 by 10 board.");
        assertEquals("Paper Man", page.getOpponentName(),
                "The match should display the robot opponent's recorded name.");
    }
}
