package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Acceptance tests for US06, automatic ship placement.
 */
class UserStory06Test {
    private WebDriver driver;
    private UserStory06 page;

    /**
     * Creates a browser at the recorded US06 viewport size.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1936, 1048));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        page = new UserStory06(driver);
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
     * Verifies that game start automatically renders a complete, valid fleet.
     */
    @Test
    @DisplayName("US06 automatically places the complete fleet when a game starts")
    void automaticallyPlacesFleetAtGameStart() throws InterruptedException {
        page.startGame();

        assertEquals(100, page.getPlayerBoardCellCount(),
                "The player's board should contain a 10 by 10 grid.");
        assertEquals(17, page.getPlayerShipCellCount(),
                "The automatically placed fleet should occupy 17 cells.");
        assertEquals(List.of(2, 3, 3, 4, 5), page.getPlayerShipLengths(),
                "The rendered fleet should contain ships of lengths 2, 3, 3, 4, and 5.");
        assertTrue(page.hasValidPlayerFleetPlacement(),
                "Each randomized ship should occupy a straight, contiguous, non-overlapping placement.");
        Thread.sleep(5_000);
    }
}
