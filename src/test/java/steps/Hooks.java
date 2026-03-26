package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import pages.Base; // Importando a sua classe Base que está em pages


public class Hooks {

    @Before
    public void iniciarCenario(){
        Base.iniciarDriver(); // Chama o método estático da sua classe Base
    }

    @After
    public void tearDown(Scenario scenario){  
        // 1. Se o teste falhar, tira o print PRIMEIRO
    if (scenario.isFailed()) {
        Base.tirarScreenshot(); 
    }
    
    // 2. Depois encerra o driver
        Base.encerrarDriver(); // Garante o encerramento da sessão no Sauce Labs
    }
    
}
