package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Selenide test for US16, creating and opening a game invitation.
 */
public class US16CriarConviteParaJogarSelenideTest {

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
     * Accepts cookie consent, creates a game, registers the player
     * and selects the invitation link.
     */
    @Test
    @DisplayName("US16 - Create a game invitation")
    public void shouldCreateAGameInvitation() {
        acceptCookieConsent();
        $(".w-100:nth-child(1) .flex-grow-1").shouldBe(visible).click();
        $(".input-xl").shouldBe(visible).setValue("Afonso");
        $(".p-3 > .btn").shouldBe(visible).click();

        SelenideElement invitationLink = $(".copy-text > span");
        invitationLink.shouldBe(visible)
                .shouldHave(text("https://papergames.io/en/r/"))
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
