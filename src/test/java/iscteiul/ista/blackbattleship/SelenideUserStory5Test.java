package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Suite Selenide da US05. */
public class SelenideUserStory5Test extends SelenideTestBase {
    @Test
    @DisplayName("US05 - A frota de navios é apresentada (Selenide)")
    void shouldDisplayFleetOnPlayerBoard() {
        SelenideBattleshipPage page = new SelenideBattleshipPage();
        page.openHomePage();
        page.startGameAgainstRobot();

        assertTrue(page.hasVisibleFleet());
    }
}
