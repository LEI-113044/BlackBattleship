package iscteiul.ista.blackbattleship;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object comum para a aplicação Battleship online. */
public class BattleshipPage {
    public static final String URL = "https://papergames.io/en/battleship";

    private static final By BOARD_CELL = By.cssSelector(".intersection");
    private static final By SHIP_CELL = By.cssSelector("[class^='cell-'] .magictime");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playVsRobotButton;

    @FindBy(css = "input.input-xl")
    private WebElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.titleContains("Battleship"));
    }

    public boolean hasMainHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(normalize-space(), 'Battleship Online')]")
        )).isDisplayed();
    }

    public boolean hasPlayWithFriendOption() {
        return driver.findElement(By.cssSelector(".w-100:nth-child(1) .flex-grow-1")).isDisplayed();
    }

    public boolean hasPlayVsRobotOption() {
        return playVsRobotButton.isDisplayed();
    }

    public void startGameAgainstRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();

        try {
            wait.until(ExpectedConditions.visibilityOf(nicknameInput));
            nicknameInput.clear();
            nicknameInput.sendKeys("Teste113044");
            wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // O jogo pode reutilizar o nickname guardado no navegador.
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(BOARD_CELL));
    }

    public boolean hasBoard() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(BOARD_CELL)).isDisplayed();
    }

    public int countVisibleBoardCells() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(BOARD_CELL));
        List<WebElement> cells = driver.findElements(BOARD_CELL);
        // A partida apresenta dois tabuleiros. As primeiras 100 células
        // correspondem ao tabuleiro do jogador, que é o alvo da US04.
        return Math.min(cells.size(), 100);
    }

    public boolean hasVisibleFleet() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(BOARD_CELL));
        return !driver.findElements(SHIP_CELL).isEmpty();
    }
}
