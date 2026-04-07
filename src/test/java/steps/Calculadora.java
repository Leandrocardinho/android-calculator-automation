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
    @CsvFileSource(resources = "/csv/massaCalc.csv", numLinesToSkip = 1, delimiter = ',') //numLinesToSkip estou pedindo para pular a primeira linha
    public void calculadoraDDT(
        int id, 
        String n1,
        String operacao,
        String n2,
        String esperado
    ){ 
        // Personaliza o nome da execução no menu lateral do Allure com os dados do CSV
        // Cria uma tabela de parâmetros no relatório para facilitar a conferência da massa
    Allure.getLifecycle().updateTestCase(result -> result.setName("Teste " + operacao + ": " + n1 + " e " + n2 + " (ID: " + id + ")"));
    Allure.parameter("Primeiro Número", n1);
    Allure.parameter("Operação", operacao);
    Allure.parameter("Segundo Número", n2);
    Allure.parameter("Resultado Esperado", esperado);
    
    try {
        // 1. Inicia o driver (Sessão Sauce Labs/Local)
        Base.iniciarDriver();

        // 2. Garante a inicialização da Page
        if (page == null) {
            page = new CalculadoraPage(Base.driver);
        }

        // 3. Execução dos Passos
        page.clicarNumero(n1);
        
        // --- LÓGICA MULTI-OPERAÇÃO ---
        // Aqui decidimos qual botão clicar baseado no CSV
        String op = operacao.toLowerCase().trim();
        
        if (op.equals("soma") || op.equals("+")) {
            page.clicarOperacao(); // seu método de soma
        } 
        else if (op.equals("subtracao") || op.equals("-")) {
            page.clicarSubtracao();
        } 
        else if (op.equals("multiplicacao") || op.equals("*") || op.equals("x")) {
            page.clicarMultiplicacao();
        }
        else if (op.equals("divisao") || op.equals("/")) {
            page.clicarDivisao();
        }
        else {
            throw new IllegalArgumentException("Operação desconhecida no CSV: " + operacao);
        }
        
        page.clicarNumero(n2);
        page.clicarIgual();

        // 4. Validação
        String resultadoAtual = page.Resultado();
        assertEquals(esperado, resultadoAtual, "O cálculo de " + operacao + " falhou!");

    }finally {
        // Encerra a sessão no Sauce Labs 
        // para não dar o timeout de 90 segundos
        if (Base.driver != null) {
            Base.encerrarDriver();
           }
        }
    }
}