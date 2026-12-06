package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class (Selenium WebDriver + JUnit) do cenário US12 - Alternar os turnos.
 */
public class US12AlterarTurnosTest {

    private WebDriver driver;
    private US12AlterarTurnos pagina;

    /** Abre o jogo e entra numa partida contra o computador. */
    @BeforeEach
    public void preparar() {
        driver = new ChromeDriver();
        pagina = new US12AlterarTurnos(driver);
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

    /** Depois de um disparo, o adversário joga e o turno volta ao jogador. */
    @Test
    @DisplayName("US12 (Selenium) - Alternar os turnos")
    public void turnoAlternaEntreJogadores() {
        assertTrue(pagina.indicadorTurnoPresente(), "O indicador de jogador ativo deve estar visível no início");

        pagina.dispararNoTabuleiroDeAtaque();
        pagina.aguardarJogadaDoAdversario();

        assertTrue(pagina.indicadorTurnoPresente(), "O turno deve voltar ao jogador depois da jogada do adversário");
    }
}
