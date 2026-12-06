package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.selenide.AllureSelenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

/** Configuração partilhada pelos testes Selenide da suite. */
public abstract class SelenideTestBase {
    @BeforeEach
    void setUpSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 30_000;
        Configuration.headless = false;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @AfterEach
    void tearDownSelenide() {
        Selenide.closeWebDriver();
    }
}
