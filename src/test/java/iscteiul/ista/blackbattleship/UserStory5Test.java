package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Testes de aceitação da US05. */
public class UserStory5Test extends BattleshipTestBase {
    @Test
    @DisplayName("US05 - A frota de navios é apresentada")
    void shouldDisplayFleetOnPlayerBoard() {
        UserStory5 page = new UserStory5(driver);
        page.open();
        page.startGameAgainstRobot();

        assertTrue(page.hasVisibleFleet());
    }
}
