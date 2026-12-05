package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Testes de aceitação da US04. */
public class UserStory4Test extends BattleshipTestBase {
    @Test
    @DisplayName("US04 - O tabuleiro contém uma grelha de 10x10")
    void shouldDisplayOneHundredBoardCells() {
        UserStory4 page = new UserStory4(driver);
        page.open();
        page.startGameAgainstRobot();

        assertEquals(100, page.countVisibleBoardCells());
    }
}
