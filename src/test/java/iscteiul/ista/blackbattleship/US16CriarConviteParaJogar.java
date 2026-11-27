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
 * US16 – Criar um convite para jogar.
 *
 * <p>Encapsula os localizadores e as interações registadas em
 * {@code TestSuite_123572.side}.</p>
 */
public class US16CriarConviteParaJogar {

    private static final By COOKIE_CONSENT_BUTTON =
            By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By FIRST_GAME_OPTION_TOUCH_TARGET =
            By.cssSelector(".w-100:nth-child(1) .mat-mdc-button-touch-target");
    private static final By FIRST_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(1) .flex-grow-1");
    private static final By PLAYER_NAME_FIELD = By.cssSelector(".input-xl");
    private static final By CONTINUE_BUTTON = By.cssSelector(".p-3 > .btn");
    private static final By COPY_INVITE_CONTROL = By.cssSelector(".copy-text > span");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    /**
     * Cria o Page Object associado ao navegador.
     *
     * @param driver navegador controlado pelo teste
     */
    public US16CriarConviteParaJogar(WebDriver driver) {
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
     * Passa o rato sobre o controlo da primeira opção de jogo.
     */
    public void hoverOverFirstGameOptionControl() {
        actions.moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        FIRST_GAME_OPTION_TOUCH_TARGET)))
                .perform();
    }

    /**
     * Seleciona a primeira opção de jogo para criar a partida.
     */
    public void selectFirstGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(FIRST_GAME_OPTION)).click();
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
     * Verifica se o texto do convite está visível.
     *
     * @return {@code true} se o texto do convite estiver visível
     */
    public boolean isCopyInviteControlVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(COPY_INVITE_CONTROL))
                .isDisplayed();
    }

    /**
     * Clica no controlo de cópia do convite.
     */
    public void copyInvite() {
        wait.until(ExpectedConditions.elementToBeClickable(COPY_INVITE_CONTROL)).click();
    }
}
