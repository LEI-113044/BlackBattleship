package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

    private static final By SECOND_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By FIRST_GAME_OPTION =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");
    private static final By COPY_INVITE_CONTROL = By.cssSelector(".fa-copy > path");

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
     * Passa o rato sobre a segunda opção de jogo.
     */
    public void hoverOverSecondGameOption() {
        actions.moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(SECOND_GAME_OPTION)))
                .perform();
    }

    /**
     * Passa o rato sobre a primeira opção de jogo.
     */
    public void hoverOverFirstGameOption() {
        actions.moveToElement(
                wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_GAME_OPTION)))
                .perform();
    }

    /**
     * Seleciona a primeira opção de jogo para criar a partida.
     */
    public void selectFirstGameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(FIRST_GAME_OPTION)).click();
    }

    /**
     * Verifica se o controlo para copiar o convite está visível.
     *
     * @return {@code true} se o controlo de cópia estiver visível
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
