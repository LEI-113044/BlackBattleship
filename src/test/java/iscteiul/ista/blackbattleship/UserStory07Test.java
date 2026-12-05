package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Acceptance tests for US07, viewing the opponent's board.
 */
class UserStory07Test {
    private WebDriver driver;
    private UserStory07 page;

    /**
     * Creates a browser at the recorded US07 viewport size.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1296, 688));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        page = new UserStory07(driver);
    }

    /**
     * Closes the browser after each acceptance test.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifies that the opponent's complete board is visible with its UI label.
     */
    @Test
    @DisplayName("US07 displays the opponent's board during a robot game")
    void displaysOpponentBoard() throws InterruptedException {
        page.startGame();

        assertTrue(page.isOpponentBoardDisplayed(),
                "The opponent's board panel should be visible.");
        assertEquals(100, page.getOpponentBoardCellCount(),
                "The opponent's board should display a 10 by 10 grid.");
        assertEquals("Your boats", page.getPlayerBoardHeading(),
                "The player's own board should remain identifiable.");
        assertTrue(Set.of("Attack your opponent!", "Your opponent's boats")
                        .contains(page.getOpponentBoardHeading()),
                "The opponent board should display the active attack or waiting label.");
        Thread.sleep(5_000);
    }
}
