package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import io.qameta.allure.Allure;
import model.CalculadoraDDT;
import pages.Base;
import pages.CalculadoraPage;

public class Calculadora  {

    //page aqui em cima
    private CalculadoraPage page;
    
    @Dado("que a calculadora Google foi iniciado com sucesso")
        public void que_a_calculadora_google_foi_iniciado_com_sucesso() {
             page = new CalculadoraPage(Base.driver);
            assertTrue(page.verificarSeCalculadoraAbriu());
    }
    @Quando("seleciono o numero {int}")
        public void seleciono_o_numero(String num) {
          page.clicarNumero(num);
          
    }
    @E("escolho a soma")
        public void escolho_a_soma() {
            page.clicarOperacao();
            
    }

    @E("seleciono o segundo numero {int}")
    public void seleciono_o_segundo_numero(String num2){
        page.clicarNumero(num2);

    }
    @E("seleciono o botao igual")
    public void seleciono_o_botao_igual() {
        page.clicarIgual();
    }
    @Entao("o visor deve exibir o resultado {string}")
        public void o_visor_deve_exibir_o_resultado(String esperado) {
            String ResultadoNatela = page.Resultado(); //resultado real recebe o resultado que aparece no visor

            //Compara o resultado, mudei o esperado para String
            assertEquals(esperado, ResultadoNatela);
    }

    @ParameterizedTest  //DDT
    @CsvFileSource(resources = "/csv/massaSoma.csv", numLinesToSkip = 1, delimiter = ',') //numLinesToSkip estou pedindo para pular a primeira linha
    public void testSomaDDT(
        int id, 
        String n1,
        String operacao,
        String n2,
        String esperado
    ){ 
        // Personaliza o nome da execução no menu lateral do Allure com os dados do CSV
        // Cria uma tabela de parâmetros no relatório para facilitar a conferência da massa
    Allure.getLifecycle().updateTestCase(result -> result.setName("Soma de " + n1 + " + " + n2 + " (ID: " + id + ")"));
    Allure.parameter("Primeiro Número", n1);
    Allure.parameter("Operação", operacao);
    Allure.parameter("Segundo Número", n2);
    Allure.parameter("Resultado Esperado", esperado);
    
    try {
        // 1. Inicia o motor e a página
        Base.iniciarDriver(); // Acorda o Sauce Labs/Appium

        // 1.2. Criando a classe para receber o dado
        CalculadoraDDT massa = new CalculadoraDDT();

        // 2. Parâmetros do CSV aos atributos da classe
        massa.id = id;
        massa.numero1 = n1;
        massa.operacao = operacao;
        massa.numero2 = n2;
        massa.resultadoEsperado = esperado;
  

    // 3. Garantir que a página está inicializada (caso o Cucumber não tenha feito)
    if (page == null) {
        page = new CalculadoraPage(Base.driver);
    }

    // 4. Execução dos passos usando o objeto 'massa'
    page.clicarNumero(massa.numero1);
    
    // Logica para escolher a operação 
    if (massa.operacao.equalsIgnoreCase("soma")) {
        page.clicarOperacao();
    }
    
    page.clicarNumero(massa.numero2);
    page.clicarIgual();

    // 5. Validação (Assert)
    String resultadoAtual = page.Resultado();
    assertEquals(massa.resultadoEsperado, resultadoAtual);

    }finally {
        // Encerra a sessão no Sauce Labs 
        // para não dar o timeout de 90 segundos
        if (Base.driver != null) {
            Base.encerrarDriver();;
           }
        }
    }
}
