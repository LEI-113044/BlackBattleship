package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Acceptance tests for US21, defining the player's nickname.
 */
class UserStory21Test {
    private WebDriver driver;
    private UserStory21 page;

    /**
     * Creates a browser at the recorded US21 viewport size.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1296, 688));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        page = new UserStory21(driver);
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
     * Verifies that the nickname entered and confirmed during setup appears in the match.
     */
    @Test
    @DisplayName("US21 displays the confirmed player nickname in the match")
    void displaysConfirmedNicknameInMatch() throws InterruptedException {
        page.startGameWithRecordedNickname();

        assertEquals("GOAT", page.getDisplayedNickname(),
                "The nickname entered before the match should identify the player in the interface.");
        Thread.sleep(5_000);
    }
}
