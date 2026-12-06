package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Suite Selenide da US01. */
public class SelenideUserStory1Test extends SelenideTestBase {
    @Test
    @DisplayName("US01 - A página inicial apresenta as opções principais (Selenide)")
    void shouldDisplayHomePageAndMainOptions() {
        SelenideBattleshipPage page = new SelenideBattleshipPage();
        page.openHomePage();

        assertTrue(page.hasMainHeading());
        assertTrue(page.hasPlayWithFriendOption());
        assertTrue(page.hasPlayVsRobotOption());
    }
}
