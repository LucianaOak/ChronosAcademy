package br.com.chronosAcademy.automacaoweb;

import br.com.chronosAcademy.core.Driver;
import br.com.chronosAcademy.enuns.Browser;
import br.com.chronosAcademy.maps.PrincipalMap;
import br.com.chronosAcademy.pages.CursoPage;
import br.com.chronosAcademy.pages.PrincipalPage;
import io.cucumber.java.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.Assert.assertEquals;


public class TesteWeb {
    WebDriver driver;
    Driver driverWeb;
    PrincipalPage principalPage;
    CursoPage cursoPage;

    @Before
    public void inicializaTeste() {
        driverWeb = new Driver(Browser.CHROME);
        driver = Driver.getDriver();
        driver.get("https://www.chronosacademy.com.br");
        principalPage = new PrincipalPage(driver);
    }

    @Test
    public void primeiroTeste() {
        String titulo = principalPage.getTitulo();
        assertEquals("Porque Tempo É Conhecimento.", titulo);
    }

    @Test
    public void segundoTeste() {
        clickBotao();
        String titulo = getTitulo2();
        assertEquals("CURSOS:", titulo);
    }

    private String getTitulo2() {
        String xpathTitulo = "//h2[contains(translate(text(), 'cursos', 'CURSOS'), 'CURSOS:')]";
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        WebElement tituloElemento = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(By.xpath(xpathTitulo)));
        return tituloElemento.getText().trim().toUpperCase();
    }


    private void clickBotao() {
        String xpathBotao = "//section[2]/div[3]//a";
        WebElement btnTitulo = driver.findElement(By.xpath(xpathBotao));
        btnTitulo.click();

        for (String aba : driver.getWindowHandles()) {
            driver.switchTo().window(aba);
        }
    }

    @After
    public void finalizaTeste() {
        driver.quit();
    }
}








