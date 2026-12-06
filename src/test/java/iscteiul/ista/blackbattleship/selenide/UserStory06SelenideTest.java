package iscteiul.ista.blackbattleship.selenide;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import java.util.List;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory06Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide acceptance test for US06 automatic ship placement.
 */
class UserStory06SelenideTest {

    /**
     * Configures a visible browser and enables Allure's Selenide event listener.
     */
    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1936x1048";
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
     * Verifies that starting a game automatically places the complete valid fleet.
     */
    @Test
    @DisplayName("US06 automatically places the complete fleet when a game starts (Selenide)")
    void automaticallyPlacesFleetAtGameStart() {
        UserStory06Page page = page(UserStory06Page.class);
        page.startGame();

        assertEquals(100, page.getPlayerBoardCellCount(),
                "The player's board should contain a 10 by 10 grid.");
        assertEquals(17, page.getPlayerShipCellCount(),
                "The automatically placed fleet should occupy 17 cells.");
        assertEquals(List.of(2, 3, 3, 4, 5), page.getPlayerShipLengths(),
                "The rendered fleet should contain ships of lengths 2, 3, 3, 4, and 5.");
        assertTrue(page.hasValidFleetPlacement(),
                "Each randomized ship should occupy a straight, contiguous, non-overlapping placement.");
    }
}
