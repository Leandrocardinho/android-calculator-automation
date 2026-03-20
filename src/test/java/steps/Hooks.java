package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.Base; // Importando a sua classe Base que está em pages

public class Hooks {

    @Before
    public void iniciarCenario(){
        Base.iniciarDriver(); // Chama o método estático da sua classe Base
    }

    @After
    public void tearDown(){
        Base.encerrarDriver(); // Garante o encerramento da sessão no Sauce Labs
    }
    
}
