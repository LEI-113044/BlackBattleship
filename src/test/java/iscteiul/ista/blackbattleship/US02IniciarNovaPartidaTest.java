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
 * Testes JUnit para o cenário US02 – Iniciar uma nova partida.
 *
 * <p>O teste reproduz a sequência definida em {@code TestSuite_123572.side}
 * e delega as interações com a página ao respetivo Page Object.</p>
 */
public class US02IniciarNovaPartidaTest {

    private WebDriver driver;
    private US02IniciarNovaPartida gamePage;

    /**
     * Abre a página do jogo e prepara o navegador para o cenário.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1076, 816));
        driver.get("https://papergames.io/en/battleship");
        gamePage = new US02IniciarNovaPartida(driver);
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
     * Aceita o consentimento, inicia uma partida e regista o jogador convidado.
     */
    @Test
    @DisplayName("US02 – Iniciar uma nova partida")
    public void shouldStartANewGame() {
        gamePage.acceptCookieConsent();
        gamePage.selectNewGameOption();
        gamePage.registerPlayer("Afonso");
        gamePage.continueRegistration();

        assertTrue(gamePage.isGameBoardAvailable(),
                "O tabuleiro deve estar disponível depois de iniciar a partida.");
    }
}
