package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para as operações da página do cenário
 * US19 – Abandonar uma partida.
 *
 * <p>Encapsula os localizadores e as interações registadas em
 * {@code TestSuite_123572.side}.</p>
 */
public class US19AbandonarPartida {

    private static final By FIRST_GAME_OPTION_FRONT =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg > .front");
    private static final By SECOND_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By ABORT_GAME_BUTTON =
            By.xpath("//button[contains(.,'Abort game')]");
    private static final By CONFIRM_LEAVE_BUTTON =
            By.cssSelector(".btn-danger");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    /**
     * Cria o Page Object associado ao navegador.
     *
     * @param driver navegador controlado pelo teste
     */
    public US19AbandonarPartida(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    /**
     * Passa o rato sobre a primeira opção de jogo.
     */
    public void hoverOverFirstGameOption() {
        actions.moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_GAME_OPTION_FRONT)))
                .perform();
    }

    /**
     * Seleciona a segunda opção de jogo para iniciar uma partida.
     */
    public void selectSecondGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(SECOND_GAME_OPTION)).click();
    }

    /**
     * Passa o rato sobre a ação de abandonar a partida.
     */
    public void hoverOverAbortGameButton() {
        actions.moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(ABORT_GAME_BUTTON)))
                .perform();
    }

    /**
     * Seleciona a ação de abandonar a partida.
     */
    public void selectAbortGame() {
        wait.until(ExpectedConditions.elementToBeClickable(ABORT_GAME_BUTTON)).click();
    }

    /**
     * Confirma o abandono da partida no diálogo de confirmação.
     */
    public void confirmLeaveGame() {
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_LEAVE_BUTTON)).click();
    }

    /**
     * Aguarda que o diálogo de confirmação de abandono desapareça.
     *
     * @return {@code true} quando o botão de confirmação deixa de estar visível
     */
    public boolean isLeaveConfirmationClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(CONFIRM_LEAVE_BUTTON));
    }
}
