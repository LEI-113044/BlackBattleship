package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Suite Selenide da US04. */
public class SelenideUserStory4Test extends SelenideTestBase {
    @Test
    @DisplayName("US04 - O tabuleiro contém uma grelha de 10x10 (Selenide)")
    void shouldDisplayOneHundredBoardCells() {
        SelenideBattleshipPage page = new SelenideBattleshipPage();
        page.openHomePage();
        page.startGameAgainstRobot();

        assertEquals(100, page.countVisibleBoardCells());
    }
}
