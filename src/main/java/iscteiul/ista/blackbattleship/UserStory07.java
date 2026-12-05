package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page object for US07, viewing the opponent's board.
 */
public class UserStory07 extends BattleshipPage {
    @FindBy(css = "#battleships .opponent")
    private WebElement opponentBoard;

    @FindBy(css = "#battleships .opponent .header")
    private WebElement opponentBoardHeader;

    @FindBy(css = "#battleships .current-player .header")
    private WebElement playerBoardHeader;

    /**
     * Creates the US07 page object.
     *
     * @param driver active browser session
     */
    public UserStory07(WebDriver driver) {
        super(driver);
    }

    /**
     * Starts a robot game from the recorded English Battleship landing page.
     */
    public void startGame() {
        startRobotGameFromEnglishBattleshipsPage();
    }

    /**
     * Checks whether the opponent's board panel is displayed.
     *
     * @return {@code true} after the opponent panel is visible
     */
    public boolean isOpponentBoardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(opponentBoard)).isDisplayed();
    }

    /**
     * Returns the number of rendered cells on the opponent's board.
     *
     * @return opponent-board cell count
     */
    public int getOpponentBoardCellCount() {
        return countOpponentBoardCells();
    }

    /**
     * Returns the visible opponent-board heading for the current turn.
     *
     * @return visible board heading text
     */
    public String getOpponentBoardHeading() {
        wait.until(ExpectedConditions.visibilityOf(opponentBoardHeader));
        wait.until(driver -> !opponentBoardHeader.getText().isBlank());
        return opponentBoardHeader.getText().replaceAll("\\s+", " ").trim();
    }

    /**
     * Returns the visible heading for the player's own board.
     *
     * @return player-board heading text
     */
    public String getPlayerBoardHeading() {
        wait.until(ExpectedConditions.visibilityOf(playerBoardHeader));
        wait.until(driver -> !playerBoardHeader.getText().isBlank());
        return playerBoardHeader.getText().replaceAll("\\s+", " ").trim();
    }
}
