📱 Android Calculator Automation (BDD + Appium + Allure)
Projeto de automação de testes mobile para a calculadora Android utilizando Appium + Cucumber (BDD), com execução em nuvem (Sauce Labs) e relatórios dinâmicos (Allure Report).

🚀 Tecnologias Utilizadas
Java 17

Appium (AndroidDriver / UiAutomator2)

Cucumber (BDD)

JUnit 5

Allure Report (Relatórios detalhados)

Sauce Labs (Execução em nuvem)

Page Object Model (POM)

Maven

📊 Relatórios e Visibilidade (Allure)
O projeto está configurado com o Allure Framework, proporcionando:

Step-by-Step Logging: Cada clique e ação no app é registrado com a anotação @Step.

Screenshots: Captura automática da tela em caso de falhas (Screenshots on Failure).

DDT Visibility: Visualização clara de cada variação de massa de dados vinda do CSV.

🧠 Arquitetura do Projeto
O projeto segue as melhores práticas de engenharia de software:

Base: Gerencia o ciclo de vida do driver e as Remote Capabilities do Sauce Labs.

CommonPage: Centraliza a inicialização dos elementos via PageFactory com AppiumFieldDecorator.

Pages (POM): Encapsula os seletores @AndroidFindBy e a lógica de interação.

Diferencial: Lógica de teclado dinâmico via for-each, permitindo digitar qualquer sequência numérica (ex: 10, 100) sem mapeamento estático.

Steps & Hooks: Orquestração do BDD e controle de @Before/@After.

Model (DDT): Estrutura de dados para testes parametrizados via arquivo CSV.

⚙️ Como Executar
Clone o projeto:
git clone https://github.com/Leandrocardinho/android-calculator-automation.git

Configurar Sauce Labs:
No arquivo Base.java, insira sua URL do Sauce Labs:
https://<user>:<key>@ondemand.saucelabs.com:443/wd/hub

Executar os testes:
mvn clean test -Dtest=Calculadora

Gerar o Relatório Allure:
Após o término dos testes, execute:
allure serve target/allure-results
