package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

    private static final By COOKIE_CONSENT_BUTTON =
            By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By SECOND_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By PLAYER_NAME_FIELD = By.cssSelector(".input-xl");
    private static final By CONTINUE_BUTTON = By.cssSelector(".p-3 > .btn");
    private static final By SETTINGS_MENU_BUTTON =
            By.cssSelector(".ng-star-inserted > .mat-mdc-tooltip-trigger > .mat-mdc-button-touch-target");
    private static final By ABORT_GAME_BUTTON =
            By.xpath("//button[contains(@class,'btn') and contains(.,'Abort game')]");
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
     * Aceita o consentimento de cookies apresentado pela página.
     */
    public void acceptCookieConsent() {
        wait.until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT_BUTTON)).click();
    }

    /**
     * Seleciona a opção de jogo usada no cenário.
     */
    public void selectSecondGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(SECOND_GAME_OPTION)).click();
    }

    /**
     * Preenche o nome do jogador no formulário de registo.
     *
     * @param playerName nome a usar na partida
     */
    public void registerPlayer(String playerName) {
        WebElement nameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(PLAYER_NAME_FIELD));
        nameField.clear();
        nameField.sendKeys(playerName);
    }

    /**
     * Submete o formulário de registo através do botão de continuação.
     */
    public void continueRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BUTTON)).click();
    }

    /**
     * Abre o menu de definições da partida.
     */
    public void openSettingsMenu() {
        actions.moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(SETTINGS_MENU_BUTTON)))
                .perform();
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
