package iscteiul.ista.blackbattleship;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selectors.byCssSelector;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

/** Page Object Selenide comum à suite TestSuite_113044. */
public class SelenideBattleshipPage {
    private static final String URL = "https://papergames.io/en/battleship";

    private final SelenideElement playVsRobot = $(byCssSelector(".w-100:nth-child(2) > .btn .flex-grow-1"));
    private final SelenideElement nickname = $(byCssSelector("input.input-xl"));
    private final SelenideElement continueButton = $(byCssSelector(".p-3 > .btn"));
    private final SelenideElement doNotConsentButton = $(byCssSelector("button.fc-cta-do-not-consent"));
    private final SelenideElement heading = $(byXpath("//h1[contains(normalize-space(), 'Battleship Online')]"));

    public void openHomePage() {
        open(URL);
        dismissConsentIfPresent();
    }

    private void dismissConsentIfPresent() {
        if (doNotConsentButton.is(visible, Duration.ofSeconds(5))) {
            doNotConsentButton.shouldBe(visible).click();
        }
    }

    public boolean hasMainHeading() {
        return heading.shouldBe(visible).isDisplayed();
    }

    public boolean hasPlayWithFriendOption() {
        return $(byCssSelector(".w-100:nth-child(1) .flex-grow-1")).shouldBe(visible).isDisplayed();
    }

    public boolean hasPlayVsRobotOption() {
        return playVsRobot.shouldBe(visible).isDisplayed();
    }

    public void startGameAgainstRobot() {
        playVsRobot.shouldBe(visible).click();
        if (nickname.is(visible, Duration.ofSeconds(10))) {
            nickname.shouldBe(visible).click();
            nickname.sendKeys("Teste113044");
            continueButton.shouldBe(enabled).click();
        }
        $(byCssSelector(".intersection")).shouldBe(visible);
    }

    public boolean hasBoard() {
        return $(byCssSelector(".intersection")).shouldBe(visible).isDisplayed();
    }

    public int countVisibleBoardCells() {
        ElementsCollection cells = $$(byCssSelector(".intersection"));
        cells.first().shouldBe(visible);
        return Math.min(cells.size(), 100);
    }

    public boolean hasVisibleFleet() {
        return !$$(byCssSelector("[class^='cell-'] .magictime")).isEmpty();
    }
}
