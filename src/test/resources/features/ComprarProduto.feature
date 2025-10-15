# language: pt
Funcionalidade: Comprar produtos
  Escolher e comprar produtos

  Esquema do Cenario: Comprar com Sucesso 
    Dado que acesso o site "https://www.saucedemo.com/"
    E insiro o usuario "standard_user" e a senha "secret_sauce"
    Quando clico no login
    Entao visualizo os produtos
    Quando adiciono os itens "<produto1>", "<produto2>", "<produto3>" e "<produto4>" ao carrinho
    Entao clico no carrinho
    E visualizo os produtos na tela seu carrinho
    Entao clico no checkout
    E visualizo a tela suas informacoes
    Entao insiro "<firstName>", "<lastName>" e "<postalCode>"
    E clico no continue
    Quando visualizo o preco total
    Entao clico no finish
    E visualizo a mensagem de sucesso
    E clico no back home
    Exemplos:
 | produto1                | produto2                 | produto3                | produto4                 | firstName   | lastName  | postalCode      |
 | Sauce Labs Backpack     | Sauce Labs Bike Light    | Sauce Labs Bolt T-Shirt | Sauce Labs Fleece Jacket | Ana         | Souza     | 12345000        |
