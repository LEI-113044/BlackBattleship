package iscteiul.ista.blackbattleship.selenide.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;

import org.openqa.selenium.By;

/**
 * Selenide page object for US21 defining the player's nickname.
 */
public class UserStory21Page extends BattleshipSelenidePage {
    /**
     * Opens the recorded Portuguese scenario and starts the game as GOAT.
     */
    public void startGameWithRecordedNickname() {
        openPortugueseBattleship();
        completeRobotMatchSetup();
    }

    /**
     * Returns the recorded nickname displayed in the match scoreboard.
     *
     * @return visible player nickname
     */
    public String getDisplayedNickname() {
        return $$(By.cssSelector("span.text-truncate.cursor-pointer"))
                .filter(visible)
                .findBy(com.codeborne.selenide.Condition.exactText(RECORDED_NICKNAME))
                .shouldBe(visible)
                .text()
                .trim();
    }
}
