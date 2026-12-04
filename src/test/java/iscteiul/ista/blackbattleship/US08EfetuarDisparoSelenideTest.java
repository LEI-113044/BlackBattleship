package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide test for US08, firing at a cell on the Battleship board.
 */
public class US08EfetuarDisparoSelenideTest {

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
     * Accepts cookie consent, starts a game, registers the player
     * and clicks the board cell recorded in the Selenium IDE suite.
     */
    @Test
    @DisplayName("US08 - Fire a shot")
    public void shouldFireAShot() {
        acceptCookieConsent();
        $(".w-100:nth-child(2) > .btn .flex-grow-1").shouldBe(visible).click();
        $(".input-xl").shouldBe(visible).setValue("Afonso");
        $(".p-3 > .btn").shouldBe(visible).click();

        $(".ng-star-inserted:nth-child(6) > .null:nth-child(3) > .intersection")
                .shouldBe(visible)
                .click();
    }

    /**
     * Accepts the cookie consent prompt when it is displayed.
     */
    private void acceptCookieConsent() {
        $(".fc-cta-consent").shouldBe(visible).click();
        $(".fc-cta-consent").shouldNotBe(visible);
    }
}
