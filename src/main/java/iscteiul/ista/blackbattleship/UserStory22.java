package iscteiul.ista.blackbattleship;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page object for US22, choosing to play a Battleship match against the robot.
 */
public class UserStory22 extends BattleshipPage {
    private static final String RECORDED_NICKNAME = "GOAT";

    @FindBy(css = "#battleships .opponent .table-board")
    private WebElement matchBoard;

    @FindBy(css = "span.text-truncate.cursor-pointer")
    private List<WebElement> playerNameLabels;

    /**
     * Creates the US22 page object.
     *
     * @param driver active browser session
     */
    public UserStory22(WebDriver driver) {
        super(driver);
    }

    /**
     * Follows the recorded Battleship route, selects robot play, and starts the match.
     */
    public void startRobotMatch() {
        startRobotGameFromPortugueseHomePage();
    }

    /**
     * Checks that the match board is visible after robot selection and registration.
     *
     * @return {@code true} when the match board is displayed
     */
    public boolean isMatchBoardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(matchBoard)).isDisplayed();
    }

    /**
     * Returns the opponent's displayed match name, distinct from the recorded player nickname.
     *
     * @return visible opponent name
     */
    public String getOpponentName() {
        wait.until(driver -> {
            List<String> visibleNames = getVisiblePlayerNames();
            return visibleNames.contains(RECORDED_NICKNAME)
                    && visibleNames.stream()
                            .anyMatch(name -> !name.isBlank() && !name.equals(RECORDED_NICKNAME));
        });
        return getVisiblePlayerNames().stream()
                .filter(name -> !name.isBlank() && !name.equals(RECORDED_NICKNAME))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "The match interface does not display an opponent name."));
    }

    /**
     * Returns the number of cells rendered on the opponent's board.
     *
     * @return opponent-board cell count
     */
    public int getOpponentBoardCellCount() {
        return countOpponentBoardCells();
    }

    private List<String> getVisiblePlayerNames() {
        return playerNameLabels.stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }
}
