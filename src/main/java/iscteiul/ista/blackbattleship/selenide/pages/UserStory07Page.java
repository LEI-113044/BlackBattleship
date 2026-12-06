package iscteiul.ista.blackbattleship.selenide.pages;

import static com.codeborne.selenide.Condition.visible;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Selenide page object for US07 opponent-board visualization.
 */
public class UserStory07Page extends BattleshipSelenidePage {
    @FindBy(css = "#battleships .opponent")
    private SelenideElement opponentBoard;

    @FindBy(css = "#battleships .opponent .header")
    private SelenideElement opponentHeading;

    @FindBy(css = "#battleships .current-player .header")
    private SelenideElement playerHeading;

    /**
     * Opens the recorded English Battleship route and starts a robot game.
     */
    public void startGame() {
        openEnglishBattleship();
        completeRobotMatchSetup();
    }

    /**
     * Checks whether the opponent board is visible.
     *
     * @return {@code true} when the opponent board is displayed
     */
    public boolean isOpponentBoardDisplayed() {
        return opponentBoard.shouldBe(visible).isDisplayed();
    }

    /**
     * Returns the number of rendered opponent-board cells.
     *
     * @return opponent grid cell count
     */
    public int getOpponentBoardCellCount() {
        return waitForOpponentBoardCells();
    }

    /**
     * Returns the player's visible board heading.
     *
     * @return normalized player heading text
     */
    public String getPlayerBoardHeading() {
        return playerHeading.shouldBe(visible).text().replaceAll("\\s+", " ").trim();
    }

    /**
     * Returns the opponent's current visible board heading.
     *
     * @return normalized opponent heading text
     */
    public String getOpponentBoardHeading() {
        SelenideElement heading = opponentHeading.shouldBe(visible);
        SelenideElement attackText = heading.$(".attack-text");
        SelenideElement waitingText = heading.$(".wait-text");
        SelenideElement activeText = "none".equals(attackText.getCssValue("display"))
                ? waitingText
                : attackText;
        return activeText.getAttribute("innerText").replaceAll("\\s+", " ").trim();
    }
}
