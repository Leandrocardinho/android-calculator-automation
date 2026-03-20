📱 Android Calculator Automation (BDD + Appium)

Projeto de automação de testes mobile para a calculadora Android utilizando Appium + Cucumber (BDD) com integração ao Sauce Labs.

⸻

🚀 Tecnologias Utilizadas
	•	Java
	•	Appium (AndroidDriver / UiAutomator2)
	•	Cucumber (BDD)
	•	JUnit 5
	•	Sauce Labs
	•	Page Object Model (POM)
	•	Maven

⸻

🎯 Objetivo

Automatizar testes funcionais da calculadora Android validando operações matemáticas através de:

	•	Cenários BDD (Gherkin)
	•	Testes orientados a dados (DDT)
	•	Execução em nuvem com Sauce Labs

⸻

🧠 Arquitetura do Projeto

O projeto segue boas práticas de automação:

	•	Base - Responsável por inicializar e encerrar o driver do Appium, incluindo a configuração de capabilities e integração com o Sauce Labs.
	
	•	CommonPage - Classe base das páginas, responsável por:
	•	Compartilhar a instância do driver
	•	Inicializar os elementos utilizando PageFactory com AppiumFieldDecorator
	
	•	Pages (Page Object Model)
	Contêm o mapeamento dos elementos da interface (@AndroidFindBy) e os métodos de interação com a aplicação, promovendo reutilização e manutenção facilitada.
	
	•	Steps (Cucumber)
	Implementam os passos definidos nos cenários BDD (Gherkin), conectando as regras de negócio com as ações automatizadas.
	
	•	Hooks
	Controlam o ciclo de execução dos testes:
	•	@Before → inicializa o driver antes de cada cenário
	•	@After → encerra a sessão após a execução
	
	•	Runner
	Classe responsável por executar os cenários do Cucumber utilizando a engine do JUnit Platform.
	
	•	Model (DDT)
	Representa a estrutura de dados utilizada nos testes parametrizados, permitindo execução com diferentes massas de dados via CSV.
	
  ⚙️ Configuração:
  
  Clone o projeto: git clone https://github.com/Leandrocardinho/android-calculator-automation.git

  Configurar Sauce Labs
  
  No arquivo Base.java, substitua:
  return new URL("SUA_CHAVE_AQUI");

  Pela sua URL do Sauce Labs:
  
  https://<username>:<access_key>@ondemand.saucelabs.com:443/wd/hub

  Instalar dependências:
  mvn clean install

  ▶️ Execução dos Testes

Executar testes BDD:
mvn test
  

