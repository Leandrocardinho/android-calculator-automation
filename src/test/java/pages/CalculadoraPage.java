package pages;

import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step; 
public class CalculadoraPage extends CommonPage {

    public CalculadoraPage(AndroidDriver driver) {
        super(driver);  // Manda o driver lá para a CommonPage inicializar o PageFactory

    }

    // MAPEAMENTO DOS ELEMENTOS (O PageFactory da CommonPage vai cuidar deles)
    
    @AndroidFindBy(id = "com.google.android.calculator:id/op_add")
    private WebElement botaoSoma;

    @AndroidFindBy(id = "com.google.android.calculator:id/eq")
    private WebElement botaoIgual;

    @AndroidFindBy(id = "com.google.android.calculator:id/result_final")
    private WebElement visorResultado;

    @AndroidFindBy(id = "com.google.android.calculator:id/clr")
    private WebElement botaoLimpar;

    @AndroidFindBy(id = "com.google.android.calculator:id/op_sub")
    private WebElement botaoSubtracao;

    @AndroidFindBy(id = "com.google.android.calculator:id/op_mul")
    private WebElement botaoMultiplicacao;

    @AndroidFindBy(id = "com.google.android.calculator:id/op_div")
    private WebElement botaoDivisao;

    // MÉTODOS DE AÇÃO 

    @Step("Clicando no número: {0}")    // Log para o relatório do Allure
    public void clicarNumero(String numero){
        for (char digito : numero.toCharArray()) {
        driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_" + digito)).click();
        }
    }

    @Step("Clicando no botão de Soma (+)")  // Log para o relatório do Allure
    public void clicarOperacao(){
        botaoSoma.click();  // sem findElement pois já foi mapeado via AndroiFindBy
    }
   
    @Step("Clicando no botão Igual (=)")    // Log para o relatório do Allure
    public void clicarIgual(){
        botaoIgual.click();
    }

    @Step("Lendo o resultado final no visor")   // Log para o relatório do Allure
    public String Resultado(){
        return visorResultado.getText();
    }

    @Step("Validando se a calculadora carregou ")   // Log para o relatório do Allure
    public boolean verificarSeCalculadoraAbriu(){
         return botaoLimpar.isDisplayed();
    }

    @Step("Limpando o visor (Botão AC/CLR)")    // Log para o relatório do Allure
    public void clicarLimpar() {
        botaoLimpar.click();
    }

    @Step("Clicando em Subtração (-)")
    public void clicarSubtracao() {
         botaoSubtracao.click(); }

    @Step("Clicando em Multiplicação (×)")
    public void clicarMultiplicacao() { 
        botaoMultiplicacao.click(); }

    @Step("Clicando em Divisão (÷)")
    public void clicarDivisao() {
         botaoDivisao.click(); }

    
}