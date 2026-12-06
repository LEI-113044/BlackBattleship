package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object (Selenium WebDriver) para as operações da página usadas no cenário
 * US20 - Iniciar uma nova partida depois de terminar a anterior.
 *
 * <p>Centraliza os localizadores e as interações com a página do jogo,
 * mantendo-os separados das verificações JUnit.</p>
 */
public class US20IniciarNovaPartida {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final String NICKNAME = "Jogador20";
    private static final int ESPERA_INICIO_PARTIDA_MS = 8000;

    private static final By BOTAO_COOKIES = By.cssSelector(".fc-cta-consent");
    private static final By BOTAO_JOGAR_CONTRA_COMPUTADOR =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By CAMPO_NICKNAME = By.cssSelector(".input-xl");
    private static final By BOTAO_CONFIRMAR_NICKNAME = By.cssSelector(".p-3 > .btn");
    private static final By CELULA_ATAQUE =
            By.xpath("(//*[contains(@class,'cell-5-5')])[2]/*[contains(@class,'intersection')]");
    private static final By MARCA_NA_CELULA_ATAQUE = By.xpath(
            "(//*[contains(@class,'cell-5-5')])[2]/*[contains(@class,'no-hit')"
            + " or contains(concat(' ',normalize-space(@class),' '),' hit ')]");
    private static final By BOTAO_DESISTIR = By.xpath("//*[normalize-space(text())='Resign']");
    private static final By BOTAO_CONFIRMAR_DESISTENCIA = By.cssSelector(".btn-danger");

    private final WebDriver driver;

    /**
     * Cria o Page Object associado ao navegador.
     *
     * @param driver navegador controlado pelo teste
     */
    public US20IniciarNovaPartida(WebDriver driver) {
        this.driver = driver;
    }

    /** Abre o site do jogo e define o tamanho da janela. */
    public void abrirJogo() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(1936, 1048));
    }

    /** Aceita os cookies e o nickname (se pedidos) e entra numa partida contra o computador. */
    public void iniciarPartidaContraComputador() {
        aceitarCookiesSeExistirem();
        esperar(10).until(ExpectedConditions.elementToBeClickable(BOTAO_JOGAR_CONTRA_COMPUTADOR)).click();
        indicarNicknameSeSolicitado();
    }

    /** Aguarda o início da partida (tempo equivalente ao de um utilizador humano). */
    public void aguardarInicioPartida() {
        pausar(ESPERA_INICIO_PARTIDA_MS);
    }

    private void aceitarCookiesSeExistirem() {
        try {
            esperar(5).until(ExpectedConditions.elementToBeClickable(BOTAO_COOKIES)).click();
        } catch (TimeoutException e) {
            // o aviso de cookies não foi apresentado
        }
    }

    private void indicarNicknameSeSolicitado() {
        try {
            var campo = esperar(5).until(ExpectedConditions.visibilityOfElementLocated(CAMPO_NICKNAME));
            campo.clear();
            campo.sendKeys(NICKNAME);
            esperar(5).until(ExpectedConditions.elementToBeClickable(BOTAO_CONFIRMAR_NICKNAME)).click();
        } catch (TimeoutException e) {
            // o jogo não pediu nickname
        }
    }

    private WebDriverWait esperar(long segundos) {
        return new WebDriverWait(driver, Duration.ofSeconds(segundos));
    }

    private void pausar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Dispara na célula 5-5 do tabuleiro de ataque. */
    public void dispararNoTabuleiroDeAtaque() {
        esperar(20).until(ExpectedConditions.elementToBeClickable(CELULA_ATAQUE)).click();
    }

    /** Aguarda que o disparo fique registado (marca na célula 5-5). */
    public void aguardarMarcaDoDisparo() {
        esperar(15).until(ExpectedConditions.presenceOfElementLocated(MARCA_NA_CELULA_ATAQUE));
    }

    /** Desiste da partida em curso e confirma a desistência. */
    public void desistirDaPartida() {
        esperar(15).until(ExpectedConditions.elementToBeClickable(BOTAO_DESISTIR)).click();
        esperar(15).until(ExpectedConditions.elementToBeClickable(BOTAO_CONFIRMAR_DESISTENCIA)).click();
    }

    /** Inicia uma nova partida depois de a anterior ter terminado. */
    public void iniciarNovaPartida() {
        esperar(15).until(ExpectedConditions.elementToBeClickable(BOTAO_JOGAR_CONTRA_COMPUTADOR)).click();
        pausar(ESPERA_INICIO_PARTIDA_MS);
    }

    /**
     * @return {@code true} se a célula 5-5 do tabuleiro de ataque não tiver marca de disparo
     */
    public boolean celulaDeAtaqueSemMarca() {
        return driver.findElements(MARCA_NA_CELULA_ATAQUE).isEmpty();
    }
}
