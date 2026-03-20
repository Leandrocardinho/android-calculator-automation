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

	•	Base → inicialização do driver (Appium + Sauce Labs)
	•	Pages → mapeamento e ações da UI (Page Object Model)
	•	Steps → definição dos passos do Cucumber
	•	Hooks → controle de execução (Before / After)
	•	Runner → execução dos cenários
	•	Model (DDT) → estrutura de dados para testes parametrizados.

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
  

