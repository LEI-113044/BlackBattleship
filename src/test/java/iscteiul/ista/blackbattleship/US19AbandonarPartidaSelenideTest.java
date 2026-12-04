package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide test for US19, abandoning an active Battleship game.
 */
public class US19AbandonarPartidaSelenideTest {

    private static final String GAME_URL = "https://papergames.io/en/battleship";

    /**
     * Opens the game page in a fresh Chrome session.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1076x816";
        Configuration.timeout = 15000;
        open(GAME_URL);
    }

    /**
     * Closes the browser after the scenario.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Starts a game, opens the settings menu, abandons the game
     * and confirms the action.
     */
    @Test
    @DisplayName("US19 - Abandon a game")
    public void shouldAbandonAGame() {
        $(".fc-cta-consent > .fc-button-label").shouldBe(visible).click();

        $(".w-100:nth-child(2) > .btn .flex-grow-1").shouldBe(visible).click();
        $(".input-xl").shouldBe(visible).setValue("Afonso");
        $(".p-3 > .btn").shouldBe(visible).click();

        $(".ng-star-inserted > .mat-mdc-tooltip-trigger > .mat-mdc-button-touch-target")
                .shouldBe(visible)
                .hover();
        $x("//button[contains(.,'Abort game')]")
                .shouldBe(visible)
                .click();
        $(".btn-danger").shouldBe(visible).click();

        $(".btn-danger").shouldNotBe(visible);
    }
}
