
package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import java.time.Duration;
import org.junit.jupiter.api.Test;

public class US18IdentificarAdversarioSelenideTest {

    private static final String URL =
            "https://papergames.io/en/battleship";

    private static final String NICKNAME = "Jogador18";

    private static final int ESPERA_INICIO_PARTIDA_MS = 8000;

    private final SelenideElement botaoCookies =
            $(".fc-cta-consent");

    private final SelenideElement botaoJogarContraComputador =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final SelenideElement campoNickname =
            $(".input-xl");

    private final SelenideElement botaoConfirmarNickname =
            $(".p-3 > .btn");

    private final SelenideElement nomeAdversario =
            $(".flex-grow-1:nth-child(2) > .text-truncate");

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
                .shouldBe(visible)
                .click();

        indicarNicknameSeSolicitado();
    }

    /**
     * Aguarda o início da partida.
     */
    public void aguardarInicioPartida() {
        nomeAdversario.shouldBe(
                visible,
                Duration.ofSeconds(30)
        );
    }

    /**
     * Obtém o nome do adversário apresentado no ecrã.
     */
    public String obterNomeAdversario() {
        return nomeAdversario
                .shouldBe(visible)
                .text()
                .trim();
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
     * Teste US18 - Identificar o adversário.
     */
    @Test
    public void testarIdentificacaoAdversario() {

        abrirJogo();

        iniciarPartidaContraComputador();

        aguardarInicioPartida();

        System.out.println(
                "Adversário: " + obterNomeAdversario()
        );
    }
}
