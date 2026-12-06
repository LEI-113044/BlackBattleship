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
 * Teste JUnit para o cenário US16 – Criar um convite para jogar.
 *
 * <p>Executa a sequência do cenário definida em
 * {@code TestSuite_123572.side}, delegando as interações ao Page Object.</p>
 */
public class US16CriarConviteParaJogarTest {

    private WebDriver driver;
    private US16CriarConviteParaJogar gamePage;

    /**
     * Abre a página do jogo e configura a dimensão da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1076, 816));
        driver.get("https://papergames.io/en/battleship");
        gamePage = new US16CriarConviteParaJogar(driver);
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
     * Aceita o consentimento, regista o jogador e aciona a cópia do convite.
     */
    @Test
    @DisplayName("US16 – Criar um convite para jogar")
    public void shouldCreateAndCopyGameInvite() {
        gamePage.acceptCookieConsent();
        gamePage.hoverOverFirstGameOptionControl();
        gamePage.selectFirstGameOption();
        gamePage.registerPlayer("Afonso");
        gamePage.continueRegistration();

        assertTrue(gamePage.isCopyInviteControlVisible(),
                "O link do convite deve estar visível antes de ser copiado.");
        gamePage.copyInvite();
    }
}
