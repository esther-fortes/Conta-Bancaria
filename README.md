# 🏦 Sistema Bancário em Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/POO-Programação%20Orientada%20a%20Objetos-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)

## 📌 Sobre o projeto

O Sistema Bancário em Java é uma aplicação desenvolvida 
para praticar os conceitos de Programação Orientada a 
Objetos (POO), lógica de programação e organização de 
código.

A aplicação simula operações básicas de um sistema 
bancário através do terminal, permitindo o cadastro 
de usuários, autenticação e gerenciamento de conta 
bancária.

O projeto foi desenvolvido utilizando Java puro, 
sem frameworks ou banco de dados.

## ⚙️ Funcionalidades

### Autenticação
- Cadastro de usuário;
- Validação de login e senha;
- Verificação de usuário cadastrado;
- Controle de acesso ao menu bancário.

### Operações bancárias
- Consulta de saldo;
- Depósito de valores;
- Saque de valores;
- Visualização dos dados do usuário;
- Validação de valores inválidos;
- Verificação de saldo insuficiente;
- Encerramento do atendimento.

##  Tecnologias utilizadas

- Java;
- Programação Orientada a Objetos;
- VS Code;
- Git;
- GitHub.

## Conceitos aplicados

Durante o desenvolvimento deste projeto, foram 
utilizados os seguintes conceitos:

- Classes e objetos;
- Encapsulamento;
- Atributos privados;
- Getters e setters;
- Construtores;
- Associação entre classes;
- Métodos com e sem retorno;
- Estruturas condicionais;
- Switch case;
- Estruturas de repetição;
- Validação de dados;
- Comparação de Strings com equals();
- Organização de pacotes;
- Entrada de dados com Scanner.

## 📂 Estrutura do projeto

```text
Conta-Bancaria/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── menu/
│   │   ├── MenuInicial.java
│   │   └── MenuBancario.java
│   │
│   └── model/
│       ├── Usuario.java
│       └── Conta.java
│
└── README.md
```

### Responsabilidade das classes

| Classe | Responsabilidade |
|---|---|
| Main | Inicia a aplicação |
| Usuario | Armazena os dados e realiza a autenticação |
| Conta | Gerencia o saldo e as operações bancárias |
| MenuInicial | Controla o cadastro e o login |
| MenuBancario | Exibe e controla as operações bancárias |

##  Demonstração

### Menu inicial

```text
=== BANCO JAVA ===

1 - Login
2 - Cadastro
0 - Sair

Opção:
```

### Menu bancário

```text
------ MENU -------

1 - Saldo
2 - Depositar
3 - Sacar
4 - Meus dados
0 - Sair

-------------------

Escolha uma opção:
```

### Exemplo de operação

```text
Escolha uma opção: 2
Digite o valor: 1000

Depósito realizado com sucesso!

Saldo atual: R$ 1000,00
```

## 🔗 Funcionamento do sistema

```text
Início da aplicação
        │
        ▼
   Menu inicial
        │
        ▼
Cadastro do usuário
        │
        ▼
Criação da conta bancária
        │
        ▼
Autenticação
        │
        ├── Inválida → Menu inicial
        │
        └── Válida
                │
                ▼
          Menu bancário
                │
                ├── Consultar saldo
                ├── Depositar
                ├── Sacar
                ├── Consultar dados
                └── Sair
```

## ▶️ Como executar o projeto

### Pré-requisitos

- Java JDK instalado;
- VS Code ou outra IDE compatível com Java.

### Clonar o repositório

```bash
git clone <URL_DO_REPOSITORIO>
```

### Acessar a pasta

```bash
cd Conta-Bancaria
```

### Executar

Abra o projeto no VS Code e execute o arquivo:

```text
src/app/Main.java
```

Também é possível compilar pelo terminal, a partir 
da raiz do projeto:

```bash
javac -d out src/model/Usuario.java src/model/Conta.java src/menu/MenuInicial.java src/menu/MenuBancario.java src/app/Main.java
```

Depois, execute:

```bash
java -cp out app.Main
```

## Possíveis melhorias futuras

- Cadastro de múltiplos usuários;
- Persistência de dados;
- Integração com banco de dados;
- Criptografia de senhas;
- Transferência entre contas;
- Histórico de transações;
- Tratamento de exceções;
- Interface gráfica;
- Desenvolvimento de uma API REST;
- Integração com uma interface web;
- Utilização de BigDecimal para valores monetários;
- Implementação de testes automatizados.

## Objetivo do projeto

Este projeto foi desenvolvido como parte dos meus 
estudos em Java e Programação Orientada a Objetos, 
com o objetivo de consolidar conhecimentos teóricos 
através da prática e desenvolver um portfólio de 
projetos voltado à área de Desenvolvimento de Sistemas.

## 👩‍💻 Feito por

Desenvolvido por **Esther Fortes**.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Esther%20Fortes-blue?style=for-the-badge&logo=linkedin)](https://linkedin.com/in/esther-fortes-86b248403)

---

⭐ Projeto desenvolvido para fins educacionais.
