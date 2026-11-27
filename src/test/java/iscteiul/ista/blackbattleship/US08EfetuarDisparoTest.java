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
 * Teste JUnit para o cenário US08 – Efetuar um disparo.
 *
 * <p>Executa a sequência do cenário registado em
 * {@code TestSuite_123572.side}, delegando as interações ao Page Object.</p>
 */
public class US08EfetuarDisparoTest {

    private WebDriver driver;
    private US08EfetuarDisparo battleshipPage;

    /**
     * Abre a página do jogo e configura a dimensão da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1076, 816));
        driver.get("https://papergames.io/en/battleship");
        battleshipPage = new US08EfetuarDisparo(driver);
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
     * Aceita o consentimento, prepara a partida e seleciona uma célula para disparar.
     */
    @Test
    @DisplayName("US08 – Efetuar um disparo")
    public void shouldFireAtHoveredTarget() {
        battleshipPage.acceptCookieConsent();
        battleshipPage.hoverOverGameOption();
        battleshipPage.selectGameOption();
        battleshipPage.registerPlayer("Afonso");
        battleshipPage.continueRegistration();
        assertTrue(battleshipPage.isShotTargetVisible(),
                "Deve existir um alvo visível no tabuleiro antes do disparo.");
        battleshipPage.fireAtTarget();
    }
}
