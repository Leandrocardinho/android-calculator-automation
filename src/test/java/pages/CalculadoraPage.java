package pages;

import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy; 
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

    // MÉTODOS DE AÇÃO 
    public void clicarNumero(Integer numero){
        // Esse aqui continua dinâmico
        driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_" + numero)).click();
    }
   
    public void clicarOperaçao(){
        botaoSoma.click();  // sem findElement pois já foi mapeado via AndroiFindBy
    }
   
    public void clicarIgual(){
        botaoIgual.click();
    }

    public String Resultado(){
        return visorResultado.getText();
    }

    public boolean verificarSeCalculadoraAbriu(){
         return botaoLimpar.isDisplayed();
    }

    public void clicarLimpar() {
        botaoLimpar.click();
    }
}