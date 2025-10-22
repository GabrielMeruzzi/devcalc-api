# 🧮 DevCalc — Calculadora REST com Javalin

## 📘 Descrição do Projeto
O **DevCalc** é uma API REST simples desenvolvida em **Java** utilizando o framework **Javalin**.  
O objetivo é demonstrar uma estrutura básica de aplicação web com separação entre **Controller** e **Service**, incluindo:
- Tratamento de erros com exceções personalizadas;
- Testes unitários com **JUnit 5**;
- Endpoints REST para operações matemáticas básicas (`add`, `subtract`, `multiply`, `divide`).

---

## 🧰 Ferramenta de Build
O projeto utiliza **Maven** como ferramenta de build e gerenciamento de dependências.  
Principais dependências:
- `io.javalin:javalin`
- `org.junit.jupiter:junit-jupiter`

---

## 🚀 Como Executar Localmente

### 🔧 Pré-requisitos
- **Java 17** ou superior instalado
- **Maven** instalado e configurado no PATH

### ▶️ Passos para execução

1. **Clonar o repositório:**
   ```
   git clone https://github.com/seu-usuario/devcalc.git
   cd devcalc

1. **Compilar o projeto:**
    ```
   mvn clean install

1. **Executar a aplicação:**
    ```
   mvn exec:java -Dexec.mainClass="org.example.App"

1. **Acessar a API:**
    ```
    Após iniciar, a aplicação ficará disponível em:
    http://localhost:7070