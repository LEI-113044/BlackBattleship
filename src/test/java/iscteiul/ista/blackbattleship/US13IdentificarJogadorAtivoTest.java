package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class (Selenium WebDriver + JUnit) do cenário US13 - Identificar o jogador ativo.
 */
public class US13IdentificarJogadorAtivoTest {

    private WebDriver driver;
    private US13IdentificarJogadorAtivo pagina;

    /** Abre o jogo e entra numa partida contra o computador. */
    @BeforeEach
    public void preparar() {
        driver = new ChromeDriver();
        pagina = new US13IdentificarJogadorAtivo(driver);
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
     * O jogador ativo está identificado no início e a indicação continua
     * visível depois de um disparo.
     */
    @Test
    @DisplayName("US13 (Selenium) - Identificar o jogador ativo")
    public void jogadorAtivoIdentificado() {
        String jogadorAtivo = pagina.obterNomeDoJogadorAtivo();
        System.out.println("Jogador ativo: " + jogadorAtivo);
        assertEquals("Jogador13", jogadorAtivo, "No início, o jogador ativo deve ser o próprio jogador");

        pagina.dispararNoTabuleiroDeAtaque();
        pagina.aguardarMudancaDeTurno();

        assertTrue(pagina.indicadorJogadorAtivoPresente(), "A indicação deve manter-se visível depois do disparo");
    }
}
