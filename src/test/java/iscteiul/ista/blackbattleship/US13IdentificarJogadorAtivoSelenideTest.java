
package iscteiul.ista.blackbattleship;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import java.time.Duration;
import org.junit.jupiter.api.Test;

public class US13IdentificarJogadorAtivoSelenideTest {

    private static final String URL =
            "https://papergames.io/en/battleship";

    private static final String NICKNAME = "Jogador13";

    private static final Duration TEMPO_ESPERA =
            Duration.ofSeconds(30);

    private final SelenideElement botaoCookies =
            $(".fc-cta-consent");

    private final SelenideElement botaoJogarContraComputador =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final SelenideElement campoNickname =
            $(".input-xl");

    private final SelenideElement botaoConfirmarNickname =
            $(".p-3 > .btn");

    private final SelenideElement indicadorJogadorAtivo =
            $(".progress-circle > circle");

    private final SelenideElement celulaAtaque =
            $x("(//*[contains(@class,'cell-5-5')])[2]"
                    + "/*[contains(@class,'intersection')]");

    /**
     * Abre o site do jogo.
     */
    public void abrirJogo() {
        open(URL);
    }

    /**
     * Aceita os cookies e inicia uma partida contra o computador.
     */
    public void iniciarPartidaContraComputador() {
        aceitarCookiesSeExistirem();

        botaoJogarContraComputador
                .shouldBe(visible, TEMPO_ESPERA)
                .click();

        indicarNicknameSeSolicitado();
    }

    /**
     * Aguarda o início da partida.
     */
    public void aguardarInicioPartida() {
        indicadorJogadorAtivo.shouldBe(visible, TEMPO_ESPERA);
    }

    /**
     * Verifica se o indicador do jogador ativo está visível.
     */
    public boolean indicadorJogadorAtivoPresente() {
        return indicadorJogadorAtivo.isDisplayed();
    }

    /**
     * Dispara na célula 5-5 do tabuleiro de ataque.
     */
    public void dispararNoTabuleiroDeAtaque() {
        celulaAtaque.shouldBe(visible, TEMPO_ESPERA).click();
    }

    /**
     * Aguarda a indicação do jogador ativo.
     */
    public void aguardarMudancaDeTurno() {
        indicadorJogadorAtivo.shouldBe(visible, TEMPO_ESPERA);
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
     * Devolve o número de indicadores de turno existentes.
     */
    public int numeroDeIndicadoresDeTurno() {
        return $$(".progress-circle > circle").size();
    }

    /**
     * Tenta obter o nome do jogador associado ao indicador.
     */
    public String obterNomeDoJogadorAtivo() {
        return $x(
                "//*[contains(@class,'progress-circle')]"
                        + "/ancestor::*[.//*[contains(@class,'text-truncate')]][1]"
                        + "//*[contains(@class,'text-truncate')]"
        ).shouldBe(visible).text().trim();
    }

    /**
     * Teste US13 - Identificar o jogador ativo.
     */
    @Test
    public void testarIdentificacaoJogadorAtivo() {

        abrirJogo();

        iniciarPartidaContraComputador();

        aguardarInicioPartida();

        if (!indicadorJogadorAtivoPresente()) {
            throw new AssertionError(
                    "O indicador do jogador ativo não está visível."
            );
        }

        System.out.println("Jogador ativo: "
                + obterNomeDoJogadorAtivo());

        dispararNoTabuleiroDeAtaque();

        aguardarMudancaDeTurno();

    }
}
