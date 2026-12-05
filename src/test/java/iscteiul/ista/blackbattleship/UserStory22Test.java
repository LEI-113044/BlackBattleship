package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Acceptance tests for US22, choosing to play Battleship against the robot.
 */
class UserStory22Test {
    private WebDriver driver;
    private UserStory22 page;

    /**
     * Creates a browser at the recorded US22 viewport size.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1296, 688));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        page = new UserStory22(driver);
    }

    /**
     * Closes the browser after the acceptance test.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifies the robot-selection flow starts a match with an identified opponent board.
     */
    @Test
    @DisplayName("US22 starts a robot match and displays its opponent")
    void startsRobotMatchAndIdentifiesOpponent() throws InterruptedException {
        page.startRobotMatch();

        assertTrue(page.isMatchBoardDisplayed(),
                "Selecting robot play and confirming registration should enter a match.");
        assertEquals(100, page.getOpponentBoardCellCount(),
                "The match should display the opponent's 10 by 10 board.");
        assertEquals("Paper Man", page.getOpponentName(),
                "The match should display the robot opponent's observed name.");
        Thread.sleep(5_000);
    }
}
