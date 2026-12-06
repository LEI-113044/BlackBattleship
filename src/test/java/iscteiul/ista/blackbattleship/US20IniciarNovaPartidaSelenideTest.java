
package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import java.time.Duration;
import org.junit.jupiter.api.Test;

public class US20IniciarNovaPartidaSelenideTest {

    private static final String URL =
            "https://papergames.io/en/battleship";

    private static final String NICKNAME = "Jogador20";

    private static final Duration TEMPO_ESPERA =
            Duration.ofSeconds(20);

    private final SelenideElement botaoCookies =
            $(".fc-cta-consent");

    private final SelenideElement botaoJogarContraComputador =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final SelenideElement campoNickname =
            $(".input-xl");

    private final SelenideElement botaoConfirmarNickname =
            $(".p-3 > .btn");

    private final SelenideElement celulaAtaque =
            $x("(//*[contains(@class,'cell-5-5')])[2]"
                    + "/*[contains(@class,'intersection')]");

    private final SelenideElement marcaNaCelulaAtaque =
            $x("(//*[contains(@class,'cell-5-5')])[2]"
                    + "/*[contains(@class,'no-hit') "
                    + "or contains(concat(' ',normalize-space(@class),' '),' hit ')]");

    private final SelenideElement botaoDesistir =
            $(byText("Resign"));

    private final SelenideElement botaoConfirmarDesistencia =
            $(".btn-danger");

    /**
     * Abre o site do jogo.
     */
    public void abrirJogo() {
        open(URL);
    }

    /**
     * Aceita os cookies e o nickname, se pedidos,
     * e entra numa partida contra o computador.
     */
    public void iniciarPartidaContraComputador() {

        aceitarCookiesSeExistirem();

        botaoJogarContraComputador
                .shouldBe(visible, TEMPO_ESPERA)
                .click();

        indicarNicknameSeSolicitado();

        celulaAtaque.shouldBe(visible, TEMPO_ESPERA);
    }

    /**
     * Dispara na célula 5-5 do tabuleiro de ataque.
     */
    public void dispararNoTabuleiroDeAtaque() {
        celulaAtaque
                .shouldBe(visible, TEMPO_ESPERA)
                .click();
    }

    /**
     * Aguarda que o disparo fique registado.
     */
    public void aguardarMarcaDoDisparo() {
        marcaNaCelulaAtaque.should(exist, TEMPO_ESPERA);
    }

    /**
     * Desiste da partida em curso e confirma a desistência.
     */
    public void desistirDaPartida() {

        botaoDesistir
                .shouldBe(visible, TEMPO_ESPERA)
                .click();

        botaoConfirmarDesistencia
                .shouldBe(visible, TEMPO_ESPERA)
                .click();
    }

    /**
     * Inicia uma nova partida depois de a anterior terminar.
     */
    public void iniciarNovaPartida() {

        botaoJogarContraComputador
                .shouldBe(visible, TEMPO_ESPERA)
                .click();

        celulaAtaque.shouldBe(visible, TEMPO_ESPERA);
    }

    /**
     * Verifica se a célula 5-5 não tem marca de disparo.
     */
    public boolean celulaDeAtaqueSemMarca() {
        return !marcaNaCelulaAtaque.exists();
    }

    /**
     * Aceita os cookies caso apareça o aviso.
     */
    private void aceitarCookiesSeExistirem() {

        try {
            botaoCookies
                    .shouldBe(visible, Duration.ofSeconds(5))
                    .click();

        } catch (UIAssertionError e) {
            // O aviso de cookies não foi apresentado.
        }
    }

    /**
     * Introduz o nickname caso seja solicitado.
     */
    private void indicarNicknameSeSolicitado() {

        try {
            campoNickname
                    .shouldBe(visible, Duration.ofSeconds(5))
                    .setValue(NICKNAME);

            botaoConfirmarNickname
                    .shouldBe(visible)
                    .click();

        } catch (UIAssertionError e) {
            // O jogo não pediu nickname.
        }
    }

    /**
     * Teste US20 - Iniciar uma nova partida depois de terminar a anterior.
     */
    @Test
    public void testarIniciarNovaPartida() {

        // 1. Abrir o jogo e iniciar a primeira partida.
        abrirJogo();

        iniciarPartidaContraComputador();

        // 2. Efetuar um disparo.
        dispararNoTabuleiroDeAtaque();

        aguardarMarcaDoDisparo();

        // 3. Desistir da primeira partida.
        desistirDaPartida();

        // 4. Iniciar uma nova partida.
        iniciarNovaPartida();

        // 5. Verificar se a célula está sem marcas anteriores.
        if (!celulaDeAtaqueSemMarca()) {
            throw new AssertionError(
                    "A nova partida ainda apresenta marcas da partida anterior."
            );
        }
    }
}
