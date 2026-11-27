package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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

    private static final By NEW_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(1) .flex-grow-1");
    private static final By COOKIE_CONSENT_BUTTON =
            By.cssSelector(".fc-cta-consent");
    private static final By PLAYER_NAME_FIELD =
            By.cssSelector(".input-xl");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado ao navegador.
     *
     * @param driver navegador controlado pelo teste
     */
    public US02IniciarNovaPartida(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Seleciona a opção para iniciar uma nova partida.
     */
    public void selectNewGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(NEW_GAME_OPTION)).click();
    }

    /**
     * Aceita o consentimento de cookies apresentado pela página.
     */
    public void acceptCookieConsent() {
        wait.until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT_BUTTON)).click();
    }

    /**
     * Preenche o nome do jogador e submete o formulário com Enter.
     *
     * @param playerName nome a usar na partida
     */
    public void registerPlayer(String playerName) {
        WebElement nameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(PLAYER_NAME_FIELD));
        nameField.sendKeys(playerName);
        nameField.sendKeys(Keys.ENTER);
    }

    /**
     * Aguarda que o formulário de identificação do jogador deixe de estar visível.
     *
     * @return {@code true} quando o formulário foi fechado; {@code false} se
     *         continuar visível após o tempo limite
     */
    public boolean isPlayerRegistrationClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(PLAYER_NAME_FIELD));
    }
}
