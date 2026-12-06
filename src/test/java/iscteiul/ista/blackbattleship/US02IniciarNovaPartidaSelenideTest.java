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
 * Selenide test for US02, starting a new Battleship game.
 */
public class US02IniciarNovaPartidaSelenideTest {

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
     * and verifies the board is displayed.
     */
    @Test
    @DisplayName("US02 - Start a new game")
    public void shouldStartANewGame() {
        acceptCookieConsent();
        $(".w-100:nth-child(2) > .btn .flex-grow-1").shouldBe(visible).click();
        $(".input-xl").shouldBe(visible).setValue("Afonso");
        $(".p-3 > .btn").shouldBe(visible).click();

        $(".target").shouldBe(visible);
    }

    /**
     * Accepts the cookie consent prompt when it is displayed.
     */
    private void acceptCookieConsent() {
        $(".fc-cta-consent").shouldBe(visible).click();
        $(".fc-cta-consent").shouldNotBe(visible);
    }
}
