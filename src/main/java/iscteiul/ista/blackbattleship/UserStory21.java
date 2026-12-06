package iscteiul.ista.blackbattleship;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page object for US21, defining the player's nickname before a match.
 */
public class UserStory21 extends BattleshipPage {
    private static final String RECORDED_NICKNAME = "GOAT";

    @FindBy(xpath = "//span[contains(@class,'cursor-pointer') and normalize-space()='GOAT']")
    private List<WebElement> recordedNicknameLabels;

    /**
     * Creates the US21 page object.
     *
     * @param driver active browser session
     */
    public UserStory21(WebDriver driver) {
        super(driver);
    }

    /**
     * Opens the recorded Battleship route, selects robot play, and confirms GOAT.
     */
    public void startGameWithRecordedNickname() {
        startRobotGameFromPortugueseHomePage();
    }

    /**
     * Returns the recorded nickname once it is displayed in the match interface.
     *
     * @return displayed nickname
     */
    public String getDisplayedNickname() {
        return wait.until(driver -> recordedNicknameLabels.stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .map(String::trim)
                .filter(RECORDED_NICKNAME::equals)
                .findFirst()
                .orElse(null));
    }
}
