package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para as operações da página usadas no cenário
 * US02 – Iniciar uma nova partida.
 *
 * <p>Centraliza os localizadores e as interações com a página do jogo,
 * mantendo-os separados das verificações JUnit.</p>
 */
public class US02IniciarNovaPartida {

    private static final By COOKIE_CONSENT_BUTTON =
            By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By NEW_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By PLAYER_NAME_FIELD =
            By.cssSelector(".input-xl");
    private static final By CONTINUE_BUTTON =
            By.cssSelector(".p-3 > .btn");
    private static final By GAME_BOARD_TARGET =
            By.cssSelector(".target");

    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado ao navegador.
     *
     * @param driver navegador controlado pelo teste
     */
    public US02IniciarNovaPartida(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Aceita o consentimento de cookies apresentado pela página.
     */
    public void acceptCookieConsent() {
        wait.until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT_BUTTON)).click();
    }

    /**
     * Seleciona a opção de jogo usada no cenário US02.
     */
    public void selectNewGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(NEW_GAME_OPTION)).click();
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
     * Aguarda que o tabuleiro fique disponível para jogar.
     *
     * @return {@code true} quando um alvo do tabuleiro está visível
     */
    public boolean isGameBoardAvailable() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(GAME_BOARD_TARGET))
                .isDisplayed();
    }
}
