package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para as operações da página usadas no cenário
 * US08 – Efetuar um disparo.
 *
 * <p>Encapsula os localizadores e as interações registadas em
 * {@code TestSuite_123572.side}.</p>
 */
public class US08EfetuarDisparo {

    private static final By FIRST_GAME_OPTION_FRONT =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg > .front");
    private static final By SECOND_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By SHOT_TARGET = By.cssSelector(".hover");
    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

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
     * Executa o movimento do rato sobre a primeira opção de jogo.
     */
    public void hoverOverFirstGameOption() {
        new Actions(driver).moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_GAME_OPTION_FRONT)))
                .perform();
    }

    /**
     * Seleciona a segunda opção de jogo.
     */
    public void selectSecondGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(SECOND_GAME_OPTION)).click();
    }

    /**
     * Efetua um disparo clicando no alvo indicado pelo seletor da página.
     */
    public void fireAtHoveredTarget() {
        wait.until(ExpectedConditions.elementToBeClickable(SHOT_TARGET)).click();
    }

    /**
     * Verifica se o navegador continua na página de Batalha Naval.
     *
     * @return {@code true} se o URL atual contém o URL base do jogo
     */
    public boolean isOnBattleshipPage() {
        return driver.getCurrentUrl().startsWith(BATTLESHIP_URL);
    }
}
