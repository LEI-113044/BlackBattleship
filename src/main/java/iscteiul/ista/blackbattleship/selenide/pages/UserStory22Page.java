package iscteiul.ista.blackbattleship.selenide.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;

import com.codeborne.selenide.SelenideElement;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

/**
 * Selenide page object for US22 choosing a robot opponent.
 */
public class UserStory22Page extends BattleshipSelenidePage {
    @FindBy(css = "#battleships .opponent .table-board")
    private SelenideElement opponentBoard;

    /**
     * Opens the recorded Portuguese scenario and starts a robot match.
     */
    public void startRobotMatch() {
        openPortugueseBattleship();
        completeRobotMatchSetup();
    }

    /**
     * Checks whether the opponent's game board is displayed.
     *
     * @return {@code true} when the opponent board is visible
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
     * Returns the opponent name shown alongside the recorded player name.
     *
     * @return displayed opponent name
     */
    public String getOpponentName() {
        List<String> visibleNames = $$(By.cssSelector("span.text-truncate.cursor-pointer"))
                .filter(visible)
                .texts();
        return visibleNames.stream()
                .map(String::trim)
                .filter(name -> !name.isBlank() && !name.equals(RECORDED_NICKNAME))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "The match interface does not display an opponent name."));
    }
}
