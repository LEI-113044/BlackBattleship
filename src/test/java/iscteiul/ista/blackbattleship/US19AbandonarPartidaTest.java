package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Teste JUnit para o cenário US19 – Abandonar uma partida.
 *
 * <p>Executa a sequência do cenário definida em
 * {@code TestSuite_123572.side}, delegando as interações ao Page Object.</p>
 */
public class US19AbandonarPartidaTest {

    private WebDriver driver;
    private US19AbandonarPartida gamePage;

    /**
     * Abre a página do jogo e configura a dimensão da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1076, 816));
        driver.get("https://papergames.io/en/battleship");
        gamePage = new US19AbandonarPartida(driver);
    }

    /**
     * Fecha o navegador e liberta os recursos usados pelo teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Regista o jogador, solicita o abandono da partida e confirma a ação.
     */
    @Test
    @DisplayName("US19 – Abandonar uma partida")
    public void shouldAbandonGame() {
        gamePage.acceptCookieConsent();
        gamePage.selectSecondGameOption();
        gamePage.registerPlayer("Afonso");
        gamePage.continueRegistration();
        gamePage.openSettingsMenu();
        gamePage.hoverOverAbortGameButton();
        gamePage.selectAbortGame();
        gamePage.confirmLeaveGame();

        assertTrue(gamePage.isLeaveConfirmationClosed(),
                "O diálogo de confirmação deve fechar após abandonar a partida.");
    }
}
