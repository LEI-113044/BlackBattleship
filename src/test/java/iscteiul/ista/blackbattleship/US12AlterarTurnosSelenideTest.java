package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import java.time.Duration;
import org.junit.jupiter.api.Test;

public class US12AlterarTurnosSelenideTest {

    private static final String URL =
            "https://papergames.io/en/battleship";

    private static final String NICKNAME = "Jogador12";
    private static final int ESPERA_INICIO_PARTIDA_MS = 8000;

    private static final Duration ESPERA_JOGADA_ADVERSARIO =
            Duration.ofMinutes(3);

    private final SelenideElement botaoCookies =
            $(".fc-cta-consent");

    private final SelenideElement botaoJogarContraComputador =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final SelenideElement campoNickname =
            $(".input-xl");

    private final SelenideElement botaoConfirmarNickname =
            $(".p-3 > .btn");

    private final SelenideElement indicadorTurno =
            $(".progress-circle > circle");

    private final SelenideElement celulaAtaque =
            $x("(//*[contains(@class,'cell-5-5')])[2]/*[contains(@class,'intersection')]");

    private final SelenideElement segundaMarcaDeTiro =
            $x("(//*[contains(@class,'no-hit') or contains(concat(' ',normalize-space(@class),' '),' hit ')])[2]");

    public void abrirJogo() {
        open(URL);
    }

    public void iniciarPartidaContraComputador() {
        aceitarCookiesSeExistirem();
        botaoJogarContraComputador.shouldBe(visible).click();
        indicarNicknameSeSolicitado();
    }

    public void aguardarInicioPartida() {
        sleep(ESPERA_INICIO_PARTIDA_MS);
    }

    public boolean indicadorTurnoPresente() {
        return indicadorTurno.exists();
    }

    public void dispararNoTabuleiroDeAtaque() {
        celulaAtaque.shouldBe(visible).click();
    }

    public void aguardarJogadaDoAdversario() {
        segundaMarcaDeTiro.should(exist, ESPERA_JOGADA_ADVERSARIO);
    }

    private void aceitarCookiesSeExistirem() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError e) {
            // O aviso de cookies não foi apresentado.
        }
    }

    private void indicarNicknameSeSolicitado() {
        try {
            campoNickname.shouldBe(visible, Duration.ofSeconds(5))
                    .setValue(NICKNAME);

            botaoConfirmarNickname.shouldBe(visible).click();

        } catch (UIAssertionError e) {
            // O jogo não pediu nickname.
        }
    }

    @Test
    public void testarAlternanciaDeTurnos() {
        abrirJogo();
        iniciarPartidaContraComputador();
        aguardarInicioPartida();

        assertTrue(indicadorTurnoPresente(),
                "O indicador de turno do jogador não está presente.");

        dispararNoTabuleiroDeAtaque();

        aguardarJogadaDoAdversario();
    }
}