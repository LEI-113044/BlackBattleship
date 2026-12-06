package iscteiul.ista.blackbattleship.selenide;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory21Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide acceptance test for US21 defining the player's nickname.
 */
class UserStory21SelenideTest {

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
     * Verifies that the nickname entered and confirmed during setup appears in the match.
     */
    @Test
    @DisplayName("US21 displays the confirmed player nickname in the match (Selenide)")
    void displaysConfirmedNicknameInMatch() {
        UserStory21Page page = page(UserStory21Page.class);
        page.startGameWithRecordedNickname();

        assertEquals("GOAT", page.getDisplayedNickname(),
                "The nickname entered before the match should identify the player in the interface.");
    }
}
