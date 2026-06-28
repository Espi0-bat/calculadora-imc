# Calculadora de IMC — CLI

Sistema de cálculo de Índice de Massa Corporal via linha de comando, desenvolvido como Sistematização da disciplina de Programação Orientada a Objetos (CEUB).

---

## Integrantes

- Ezer Weizmann Suaid Moutinho
- Erick Luiz Viñuales De Moraes Furtado

---

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior

Verifique com:

```bash
java -version
mvn -version
```

---

## Como compilar

```bash
mvn package
```

Isso compila o projeto, executa os testes unitários e gera o JAR em `target/`.

---

## Como executar

```bash
java -jar target/calculadora-imc-1.0.0.jar
```

Ou diretamente pelo Maven sem gerar JAR:

```bash
mvn exec:java -Dexec.mainClass="Main"
```

---

## Demonstração de uso

```
  Bem-vindo ao Sistema de Cálculo de IMC!

====================================================
   CALCULADORA DE IMC — Sistema CLI
====================================================
   [1] Cadastrar Pessoa
   [2] Cadastrar Atleta
   [3] Calcular IMC da última pessoa cadastrada
   [4] Exibir histórico de cálculos
   [0] Encerrar sistema
====================================================
   Escolha: 1

  --- Cadastro de Pessoa ---
  Nome: Maria
  Idade: 30
  Peso (kg): 70
  Altura (m): 1.75

  Cadastrado: Pessoa: Maria | Idade: 30 anos | Peso: 70.0 kg | Altura: 1.75 m
  (Altura² calculada recursivamente: 3,0625 m²)

   Escolha: 3

  Maria → IMC: 22,86 (Peso normal)

   Escolha: 2

  --- Cadastro de Atleta ---
  Nome: João
  Idade: 25
  Peso (kg): 90
  Altura (m): 1.80
  Modalidade esportiva: Natação

  Cadastrado: Pessoa: João | Idade: 25 anos | Peso: 90.0 kg | Altura: 1.80 m | Modalidade: Natação

   Escolha: 3

  João → IMC: 27,78 (Acima do ideal para atleta)

   Escolha: 4

  --- Histórico de Cálculos ---
  → Maria → IMC: 22,86 (Peso normal)
  → João  → IMC: 27,78 (Acima do ideal para atleta)
```

---

## Estrutura do projeto

```
calculadora-imc/
├── src/
│   ├── main/java/
│   │   ├── CalculadoraIMC.java          ← interface (contrato)
│   │   ├── PessoaBase.java              ← classe abstrata
│   │   ├── Pessoa.java                  ← herança + encapsulamento + interface
│   │   ├── Atleta.java                  ← herança multinível + polimorfismo
│   │   ├── Historico.java               ← parte 1 da composição
│   │   ├── SistemaIMC.java              ← parte 2 da composição + orquestração
│   │   ├── CalculadoraRecursiva.java    ← funções estáticas + recursão
│   │   ├── EntradaInvalidaException.java← exceção personalizada
│   │   └── Main.java                   ← menu CLI + ponto de entrada
│   └── test/java/
│       └── CalculadoraRecursivaTest.java← testes unitários (JUnit 5)
├── pom.xml                              ← gerenciamento de dependências (Maven)
└── README.md
```

---

## Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Interface** | `CalculadoraIMC` — contrato para calcular e classificar IMC |
| **Classe abstrata** | `PessoaBase` — molde com `exibirPerfil()` abstrato |
| **Herança** | `Pessoa → PessoaBase`; `Atleta → Pessoa → PessoaBase` |
| **Encapsulamento** | Atributos `private` em `Pessoa` com getters e setters validados |
| **Polimorfismo** | `Atleta` sobrescreve `classificarIMC()` com faixas próprias para esportistas |
| **Composição** | `SistemaIMC` possui um `Historico` (relação "tem-um") |
| **Recursão** | `CalculadoraRecursiva.potencia()` calcula altura² sem `Math.pow()` |
| **Exceções** | `EntradaInvalidaException` capturada em todos os pontos de leitura |
| **Tipos/operadores** | `double`, `int`, `String`, `boolean`; `+`, `/`, `*`, `<`, `>=`, `&&` |
| **Controles de fluxo** | `while` no menu; `if/else if/else` nas classificações; `for-each` no histórico |

---

## Dependência externa

**JUnit Jupiter 5.10.2** — framework de testes unitários padrão do ecossistema Java.  
Utilizado em `CalculadoraRecursivaTest.java` para validar a função recursiva de potência que sustenta o cálculo do IMC.
