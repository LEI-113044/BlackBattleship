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
 * US08 – Efetuar um disparo.
 *
 * <p>Encapsula os localizadores e interações registados na versão atual de
 * {@code TestSuite_123572.side}.</p>
 */
public class US08EfetuarDisparo {

    private static final By COOKIE_CONSENT_BUTTON =
            By.cssSelector(".fc-cta-consent");
    private static final By GAME_OPTION =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By PLAYER_NAME_FIELD = By.cssSelector(".input-xl");
    private static final By CONTINUE_BUTTON = By.cssSelector(".p-3 > .btn");
    private static final By SHOT_TARGET =
            By.cssSelector(".ng-star-inserted:nth-child(6) > .null:nth-child(3) > .intersection");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado ao navegador.
     *
     * @param driver navegador controlado pelo teste
     */
    public US08EfetuarDisparo(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Aceita o consentimento de cookies apresentado pela página.
     */
    public void acceptCookieConsent() {
        wait.until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT_BUTTON)).click();
    }

    /**
     * Passa o rato sobre a opção de jogo usada no cenário.
     */
    public void hoverOverGameOption() {
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(GAME_OPTION));
        new Actions(driver).moveToElement(option).perform();
    }

    /**
     * Seleciona a opção de jogo usada no cenário.
     */
    public void selectGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(GAME_OPTION)).click();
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
     * Verifica se a célula do tabuleiro selecionada no cenário está visível.
     *
     * @return {@code true} se o alvo estiver visível
     */
    public boolean isShotTargetVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SHOT_TARGET)).isDisplayed();
    }

    /**
     * Efetua um disparo clicando na célula indicada pelo cenário.
     */
    public void fireAtTarget() {
        wait.until(ExpectedConditions.elementToBeClickable(SHOT_TARGET)).click();
    }
}
