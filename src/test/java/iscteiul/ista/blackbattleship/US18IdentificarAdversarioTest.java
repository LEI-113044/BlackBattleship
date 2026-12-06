package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class (Selenium WebDriver + JUnit) do cenário US18 - Identificar o adversário.
 */
public class US18IdentificarAdversarioTest {

    private WebDriver driver;
    private US18IdentificarAdversario pagina;

    /** Abre o jogo e entra numa partida contra o computador. */
    @BeforeEach
    public void preparar() {
        driver = new ChromeDriver();
        pagina = new US18IdentificarAdversario(driver);
        pagina.abrirJogo();
        pagina.iniciarPartidaContraComputador();
        pagina.aguardarInicioPartida();
    }

    /** Fecha o browser. */
    @AfterEach
    public void terminar() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** O nome do adversário está visível durante a partida. */
    @Test
    @DisplayName("US18 (Selenium) - Identificar o adversário")
    public void adversarioIdentificado() {
        String nomeAdversario = pagina.obterNomeAdversario();
        System.out.println("Adversário: " + nomeAdversario);

        assertEquals("Paper Man", nomeAdversario);
    }
}
