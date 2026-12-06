package iscteiul.ista.blackbattleship.selenide.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.CollectionCondition.size;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;

/**
 * Common Selenide page actions for the independent Battleship acceptance suite.
 */
public abstract class BattleshipSelenidePage {
    protected static final String SITE_URL = "https://papergames.io";
    protected static final String RECORDED_NICKNAME = "GOAT";

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    protected SelenideElement battleshipsGameLink;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    protected SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    @FindBy(id = "battleships")
    protected SelenideElement game;

    /**
     * Opens the Portuguese homepage and selects Battleship before robot play.
     */
    protected final void openPortugueseBattleship() {
        open(SITE_URL + "/pt-br/");
        dismissConsentPromptIfPresent();
        battleshipsGameLink.shouldBe(visible).click();
        dismissConsentPromptIfPresent();
    }

    /**
     * Opens the recorded English Battleship page.
     */
    protected final void openEnglishBattleship() {
        open(SITE_URL + "/en/battleship");
    }

    /**
     * Selects robot play, registers the recorded guest nickname and waits for the match.
     */
    protected final void completeRobotMatchSetup() {
        playVsRobotButton.shouldBe(visible).click();
        nicknameInput.shouldBe(visible);
        dismissConsentPromptIfPresent();
        nicknameInput.setValue(RECORDED_NICKNAME);
        dismissConsentPromptIfPresent();

        try {
            continueButton.shouldBe(visible).click();
        } catch (ElementClickInterceptedException exception) {
            if (!dismissConsentPromptIfPresent()) {
                throw exception;
            }
            continueButton.shouldBe(visible).click();
        }

        game.shouldBe(visible);
    }

    /**
     * Waits for the opponent board and all of its grid cells.
     *
     * @return the rendered cell count
     */
    protected final int waitForOpponentBoardCells() {
        By board = By.cssSelector("#battleships .opponent .table-board");
        By cells = By.cssSelector("#battleships .opponent .table-board td[class^='cell-']");
        $(board).shouldBe(visible);
        $$(cells).shouldHave(size(100));
        return $$(cells).size();
    }

    private boolean dismissConsentPromptIfPresent() {
        try {
            $(By.cssSelector(
                    ".fc-consent-root .fc-choice-dialog .fc-cta-do-not-consent"))
                    .shouldBe(visible, Duration.ofSeconds(3))
                    .click();
            return true;
        } catch (ElementNotFound ignored) {
            return false;
        }
    }
}
