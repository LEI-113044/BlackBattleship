package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Testes de aceitação da US01. */
public class UserStory1Test extends BattleshipTestBase {
    @Test
    @DisplayName("US01 - A página inicial apresenta as opções principais")
    void shouldDisplayHomePageAndMainOptions() {
        UserStory1 page = new UserStory1(driver);
        page.open();

        assertTrue(page.hasMainHeading());
        assertTrue(page.hasPlayWithFriendOption());
        assertTrue(page.hasPlayVsRobotOption());
    }
}
