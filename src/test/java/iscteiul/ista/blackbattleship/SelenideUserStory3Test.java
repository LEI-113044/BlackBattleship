package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Suite Selenide da US03. */
public class SelenideUserStory3Test extends SelenideTestBase {
    @Test
    @DisplayName("US03 - O tabuleiro é apresentado (Selenide)")
    void shouldDisplayBoardsAfterStartingGame() {
        SelenideBattleshipPage page = new SelenideBattleshipPage();
        page.openHomePage();
        page.startGameAgainstRobot();

        assertTrue(page.hasBoard());
    }
}
