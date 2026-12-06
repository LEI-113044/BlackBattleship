package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class (Selenium WebDriver + JUnit) do cenário US20 - Iniciar uma nova partida.
 */
public class US20IniciarNovaPartidaTest {

    private WebDriver driver;
    private US20IniciarNovaPartida pagina;

    /** Abre o jogo e entra numa partida contra o computador. */
    @BeforeEach
    public void preparar() {
        driver = new ChromeDriver();
        pagina = new US20IniciarNovaPartida(driver);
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

    /**
     * Depois de terminar a partida, é possível iniciar outra com o tabuleiro
     * reiniciado, sem as marcas da partida anterior.
     */
    @Test
    @DisplayName("US20 (Selenium) - Iniciar uma nova partida")
    public void novaPartidaComTabuleiroReiniciado() {
        pagina.dispararNoTabuleiroDeAtaque();
        pagina.aguardarMarcaDoDisparo();

        pagina.desistirDaPartida();
        pagina.iniciarNovaPartida();

        assertTrue(pagina.celulaDeAtaqueSemMarca(), "O tabuleiro da nova partida não deve ter marcas da anterior");
    }
}
