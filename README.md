# 🏦 Sistema Bancário POO

> Um sistema de gerenciamento bancário robusto desenvolvido em Java, aplicando arquitetura MVC, Design Patterns e princípios S.O.L.I.D.

![Status](https://img.shields.io/badge/Status-Concluído-green)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![License](https://img.shields.io/badge/License-MIT-blue)

## 📋 Sobre o Projeto

Este projeto é um **Sistema de Informação Bancária** desenvolvido como requisito da disciplina de Programação Orientada a Objetos.

O objetivo principal é demonstrar a aplicação prática de **Engenharia de Software**, focando em desacoplamento, encapsulamento rigoroso e arquitetura em camadas. O sistema opera via linha de comando (CLI) com uma interface interativa, mas foi arquitetado para permitir fácil migração para interfaces gráficas ou web e banco de dados SQL sem alterar as regras de negócio.

---

## 🚀 Funcionalidades

O sistema permite a gestão completa do ciclo de vida de um cliente bancário:

* **Gestão de Contas:**
    * Abertura de Conta Corrente (com Limite de Crédito).
    * Abertura de Conta Poupança (sem limite).
    * Geração automática e única de números de conta.
* **Segurança e Acesso:**
    * Login de usuário com controle de sessão.
    * Validação forte de senhas (impede sequências numéricas, repetição de CPF, etc.).
    * Validação matemática de CPF em tempo real.
* **Operações Financeiras (Utilizando `BigDecimal`):**
    * Depósitos e Saques.
    * Transferências entre contas (transação atômica).
    * Regras de negócio específicas para cada tipo de conta (Polimorfismo).
* **Consultas e Relatórios:**
    * Extrato detalhado e imutável com histórico de transações.
    * Visualização de saldo em tempo real.
* **Integridade e Encerramento:**
    * Fechamento de conta (apenas se saldo for zero).
    * Remoção de cliente (apenas se não houver contas ativas).

---

## 🏗️ Arquitetura e Padrões de Projeto

O projeto segue estritamente o padrão arquitetural **MVC (Model-View-Controller)**.

### 1. Padrões de Projeto e Conceitos Aplicados

* **🏭 Factory Method (`ContaFactory`):** Encapsula a lógica de criação de contas, injetando dependências e gerando números únicos automaticamente.
* **💾 DAO - Data Access Object (`IContaDAO`, `ContaDAO_Memoria`):** Isola a camada de persistência. O sistema roda em memória (HashMap), mas o uso de Interfaces permite plugar um banco SQL sem quebrar o Controller.
* **🏛️ Facade (`BancoController`):** Atua como uma fachada simplificada para a View. A interface não conhece o DAO ou a Factory, apenas chama métodos de alto nível do Controller.
* **💎 Value Object (`CPF`, `Senha`, `Agencia`):** Classes imutáveis que garantem a integridade dos dados. É impossível instanciar um CPF ou uma Senha inválida no sistema.
* **🧬 Polimorfismo e Abstração (`Conta`):** A classe mãe abstrata define o contrato do método `sacar`, obrigando as classes filhas (`ContaCorrente` e `ContaPoupanca`) a implementarem suas próprias regras de saldo e limite.
* **🔋 Context Object / Singleton (`Sessao`):** Gerencia o estado do usuário logado, permitindo acesso ao contexto da sessão em diferentes camadas.

---

## 🛠️ Tecnologias Utilizadas

* **Java JDK 17:** Linguagem principal.
* **Java.math.BigDecimal:** Para precisão financeira absoluta (evitando erros de ponto flutuante).
* **Java.time:** Para manipulação correta de datas.
* **IntelliJ IDEA:** IDE de desenvolvimento.
* **Astah UML:** Para modelagem e engenharia reversa dos diagramas.

---

## 🏁 Como Executar

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/seu-usuario/sistema-bancario-poo.git](https://github.com/seu-usuario/sistema-bancario-poo.git)
    ```
2.  **Abra no IntelliJ IDEA/Eclipse/NetBeans.**
3.  **Localize a classe principal:** `src/main/java/view/Main.java`.
4.  **Execute o método `main`.**
