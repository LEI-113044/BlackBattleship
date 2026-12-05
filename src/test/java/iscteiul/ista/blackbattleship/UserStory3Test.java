package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Testes de aceitação da US03. */
public class UserStory3Test extends BattleshipTestBase {
    @Test
    @DisplayName("US03 - O tabuleiro é apresentado ao iniciar uma partida")
    void shouldDisplayBoardsAfterStartingGame() {
        UserStory3 page = new UserStory3(driver);
        page.open();
        page.startGameAgainstRobot();

        assertTrue(page.hasBoard());
    }
}
