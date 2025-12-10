package br.ufrn.imd.seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumwebdriverApplication {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            driver.manage().window().maximize();

            driver.get("https://toronto.imd.ufrn.br/keysimd/login");

            WebElement login = driver.findElement(By.name("username"));
            login.sendKeys("thanos@imd.ufrn.br");

            WebElement senha = driver.findElement(By.name("password"));
            senha.sendKeys("123456");

            WebElement enter = driver.findElement(By.id("login-button"));
            enter.click();

            Thread.sleep(5000);

            WebElement reserva = driver.findElement(By.id("j_idt88"));
            reserva.click();

            Thread.sleep(3000);

            //IA
            By checkboxLocator = By.xpath("//tr[@data-ri='0']//div[contains(@class, 'ui-chkbox-box')]");

            WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(checkboxLocator));

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", checkbox);

            System.out.println("Checkbox clicado com sucesso via JS!");

            Thread.sleep(2000);

            WebElement btnCancelar = driver.findElement(By.xpath("//a[contains(text(), 'Cancelar Selecionados')]"));
            js.executeScript("arguments[0].click();", btnCancelar);

            //Fim IA

            Thread.sleep(10000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
