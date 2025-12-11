<div align="center">

![Instituto Infnet](https://img.shields.io/badge/Instituto-Infnet-red?style=for-the-badge)
![Curso](https://img.shields.io/badge/Curso-Engenharia_de_Software-blue?style=for-the-badge)
![Disciplina](https://img.shields.io/badge/Disciplina-Clean_Code-green?style=for-the-badge)

# 🧼 Clean Code Refactoring DR2 - AT
## Sistema de Logística

![Java](https://img.shields.io/badge/Java-21-orange?logo=java)
![Maven](https://img.shields.io/badge/Maven-3.8+-blue?logo=apachemaven)
![JUnit](https://img.shields.io/badge/JUnit-5.10-green?logo=junit5&logoColor=white)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg?logo=readme&logoColor=white)](LICENSE)
![Status](https://img.shields.io/badge/Status-Completo-success)

> **Refatoração profissional do módulo de pedidos de logística aplicando Clean Code, SOLID e Design Patterns**


[![LinkedIn](https://img.shields.io/badge/LinkedIn-@becker84-0077B5?logo=linkedin)](https://linkedin.com/in/becker84)
[![GitHub](https://img.shields.io/badge/GitHub-@andrebecker84-181717?logo=github&logoColor=white)]()

</div>

---

## 📑 Índice

- [🎯 Sobre o Projeto](#-sobre-o-projeto)
- [🔍 Problema Identificado](#-problema-identificado)
- [✨ Solução Implementada](#-solução-implementada)
- [🛠️ Tecnologias](#-tecnologias)
- [🏗️ Arquitetura](#-arquitetura)
- [🚀 Como Executar](#-como-executar)
- [🧪 Testes](#-testes)
- [🖥️ Interfaces do Sistema](#-interfaces-do-sistema)
- [📂 Estrutura do Projeto](#-estrutura-do-projeto)
- [💡 Decisões Técnicas](#-decisões-técnicas)
- [📖 Documentação Completa](#-documentação-completa)

---

## 🎯 Sobre o Projeto

Este projeto consiste na **refatoração completa** de um sistema legado de gerenciamento de pedidos de entrega, aplicando princípios fundamentais de Engenharia de Software:

- **Clean Code**: Código claro, legível e manutenível
- **SOLID**: Princípios de design orientado a objetos
- **Design Patterns**: Strategy, Factory e Dependency Injection
- **Fail-Fast**: Validações rigorosas impedindo estados inválidos
- **Testabilidade**: Cobertura completa com testes automatizados

### Objetivos Principais

1. Eliminar acoplamento entre lógica de negócio e apresentação
2. Remover valores mágicos e duplicação de código
3. Implementar validações explícitas e tratamento robusto de erros
4. Criar arquitetura extensível seguindo o princípio Open-Closed
5. Garantir separação clara de responsabilidades

---

## 🔍 Problema Identificado

O código legado apresentava graves problemas estruturais:

### Código Original (Problemático)

```java
public class Pedido {
    public String endereco;
    public double peso;
    public String tipoFrete;
    public String destinatario;

    public double calcularFrete() {
        if (tipoFrete.equals("EXP")) {
            return peso * 1.5 + 10;
        } else if (tipoFrete.equals("PAD")) {
            return peso * 1.2;
        } else if (tipoFrete.equals("ECO")) {
            return peso * 1.1 - 5;
        } else {
            return 0;
        }
    }
}
```

### Problemas Críticos

| Categoria           | Problema                           | Impacto                   |
|---------------------|------------------------------------|---------------------------|
| **Encapsulamento**  | Atributos públicos sem validação   | Permite estados inválidos |
| **Valores Mágicos** | Números literais no código         | Dificulta manutenção      |
| **Acoplamento**     | Lógica misturada com apresentação  | Impossibilita testes      |
| **Duplicação**      | Cálculo repetido em vários métodos | Violação do DRY           |
| **Validações**      | Ausência total de verificações     | Falhas silenciosas        |
| **Extensibilidade** | If-else encadeado                  | Viola OCP                 |
| **Nomenclatura**    | Nomes genéricos e abreviações      | Reduz clareza             |
| **Coesão**          | Múltiplas responsabilidades        | Dificulta compreensão     |

---

## ✨ Solução Implementada

A refatoração foi conduzida seguindo as melhores práticas da indústria:

### Arquitetura em Camadas

```
┌────────────────────────────────────┐
│          UI Layer (Swing)          │  ← Interface moderna dark theme
├────────────────────────────────────┤
│           Service Layer            │  ← Lógica de aplicação
│         (EtiquetaService)          │
├────────────────────────────────────┤
│          Strategy Pattern          │  ← Cálculo de frete
│         (CalculadoraFrete)         │
├────────────────────────────────────┤
│           Factory Pattern          │  ← Criação de estratégias
│      (CalculadoraFreteFactory)     │
├────────────────────────────────────┤
│            Domain Layer            │  ← Entidades imutáveis
│             (Entrega)              │
└────────────────────────────────────┘
```

### Princípios Aplicados

#### 1. Single Responsibility Principle (SRP)
Cada classe possui uma única responsabilidade:
- `Entrega`: Representa uma entrega com dados validados
- `CalculadoraFrete`: Define contrato de cálculo
- `EtiquetaService`: Gera etiquetas e resumos
- `CalculadoraFreteFactory`: Cria instâncias de calculadoras

#### 2. Open-Closed Principle (OCP)
Sistema aberto para extensão, fechado para modificação:

```java
// Adicionar novo tipo de frete SEM modificar código existente
public class FreteSuperExpresso implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPesoEmKg() * 2.0 + 20.0;
    }
}

// Registrar no factory
factory.registrar(new FreteSuperExpresso());
```

#### 3. Liskov Substitution Principle (LSP)
Todas as implementações de `CalculadoraFrete` são intercambiáveis.

#### 4. Interface Segregation Principle (ISP)
Interfaces coesas e específicas para cada responsabilidade.

#### 5. Dependency Inversion Principle (DIP)
Dependências injetadas via construtor:

```java
public class EtiquetaService {
    private final CalculadoraFrete calculadora;

    public EtiquetaService(CalculadoraFrete calculadora) {
        this.calculadora = calculadora;
    }
}
```

---

## 🛠️ Tecnologias

| Categoria     | Tecnologia            | Versão  | Uso                           |
|---------------|-----------------------|---------|-------------------------------|
| **Linguagem** | Java                  | 21      | Desenvolvimento principal     |
| **Build**     | Maven                 | 3.8+    | Gerenciamento de dependências |
| **Testes**    | JUnit Jupiter         | 5.10    | Testes automatizados          |
| **UI**        | Swing                 | Nativo  | Interface gráfica dark theme  |
| **Padrões**   | Strategy, Factory, DI | -       | Design patterns               |

---

## 🏗️ Arquitetura

### Organização de Pacotes

```
br.com.logistica
├── domain                              → Entidades de domínio
│   └── Entrega
├── exception                           → Exceções personalizadas
│   ├── DadosInvalidosException
│   └── TipoFreteInvalidoException
├── strategy                            → Padrão Strategy para frete
│   ├── CalculadoraFrete (interface)
│   ├── FreteExpresso
│   ├── FretePadrao
│   └── FreteEconomico
├── factory                             → Padrão Factory
│   └── CalculadoraFreteFactory
├── service                             → Camada de serviços
│   └── EtiquetaService
└── ui                                  → Interface gráfica
    └── SistemaLogisticaUI
```

### Fluxo de Dados

```
[Usuário] → [UI] → [Service] → [Strategy] → [Domain]
                       ↓
                   [Factory]
```

### Padrão Strategy Implementado

O padrão Strategy elimina condicionais complexas e permite adicionar novos tipos de frete sem modificar código existente:

**Interface (Contrato)**
```java
public interface CalculadoraFrete {
    double calcular(Entrega entrega);
    String getTipoFrete();
    String getDescricao();
}
```

**Estratégias Concretas**
```java
public class FreteExpresso implements CalculadoraFrete {
    private static final double TAXA_POR_KG = 1.5;
    private static final double TAXA_FIXA = 10.0;

    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPesoEmKg() * TAXA_POR_KG + TAXA_FIXA;
    }
}
```

**Uso via Dependency Injection**
```java
CalculadoraFrete calculadora = factory.obter("EXPRESSO");
EtiquetaService service = new EtiquetaService(calculadora);
```

---

## 🚀 Como Executar

### Pré-requisitos

- Java JDK 21 ou superior
- Maven 3.8 ou superior
- IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code)

### ⚡ Execução Rápida (Recomendado)

#### Windows
```bash
run.bat
```

#### Linux/macOS
```bash
./run.sh
```

**Novo Menu Unificado com Opções:**
1. 🖥️ Executar Interface Gráfica (UI)
2. 🧪 Executar Testes com Cobertura
3. 📦 Compilar Projeto
4. 🧹 Limpar Build (mvn clean)
5. 📚 Gerar Documentação JavaDoc
6. 📊 Abrir Relatório de Cobertura
7. 📖 Abrir Documentação (doc/EXECUTAR.md)
8. ✔️ Verificar Pré-requisitos
0. 🚪 Sair

Estes scripts automatizam:
- ✅ Verificação de Java e Maven
- ✅ Compilação do projeto
- ✅ Execução da interface gráfica
- ✅ Testes com cobertura JaCoCo
- ✅ Geração de JavaDoc
- ✅ Abertura de relatórios

---

### Instalação Manual

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/clean-codeDR2_AT.git

# Navegue até o diretório
cd clean-codeDR2_AT

# Compile o projeto
mvn clean compile

# Execute os testes
mvn test

# Execute a aplicação
mvn exec:java -Dexec.mainClass="br.com.logistica.ui.SistemaLogisticaUI"
```

### Execução via IDE

1. Importe o projeto como Maven Project
2. Aguarde o download das dependências
3. Execute a classe `SistemaLogisticaUI.java`

### Gerar JAR Executável

```bash
mvn clean package
java -jar target/sistema-logistica-clean-1.0.0.jar
```

---

## 🧪 Testes

O projeto possui **cobertura de ~95%** com testes automatizados usando JUnit 5 e JaCoCo.

### ⚡ Execução Rápida de Testes (Recomendado)

#### Windows
```bash
run.bat
```
Escolha a opção **[2] - Executar Testes com Cobertura**

#### Linux/macOS
```bash
./run.sh
```
Escolha a opção **[2] - Executar Testes com Cobertura**

O menu interativo automatiza:
1. ✅ Limpeza de builds anteriores
2. ✅ Execução de todos os testes
3. ✅ Geração de relatório de cobertura JaCoCo
4. ✅ Abertura do relatório no navegador

---

### Comandos Maven

```bash
# Executar todos os testes
mvn test

# Executar com relatório de cobertura
mvn clean test jacoco:report

# Verificar cobertura mínima (80%)
mvn clean verify

# Executar testes específicos
mvn test -Dtest=EntregaTest
```

### Visualizar Relatório de Cobertura

Após executar os testes, abra o relatório em:
```
target/site/jacoco/index.html
```

### Cobertura de Testes

- ✅ **Domain Layer**: Validações e imutabilidade
- ✅ **Strategy Layer**: Cálculos de frete
- ✅ **Service Layer**: Geração de etiquetas
- ✅ **Exception Handling**: Casos de erro
- ✅ **Factory Pattern**: Criação de estratégias

### Exemplo de Teste

```java
@Test
@DisplayName("Deve lançar exceção quando peso for negativo")
void deveLancarExcecaoQuandoPesoNegativo() {
    DadosInvalidosException exception = assertThrows(
        DadosInvalidosException.class,
        () -> new Entrega("João Silva", "Rua A, 123", -5)
    );

    assertEquals("O peso deve ser maior que zero", exception.getMessage());
}
```

---

## 🖥️ Interfaces do Sistema

O projeto oferece duas interfaces distintas: **CLI (Menu Interativo)** e **Interface Gráfica Swing**.

### Interface CLI (Menu Interativo)

Uma interface de linha de comando moderna com tema **Aura**, oferecendo acesso rápido a todas as funcionalidades.

#### Características
- **Design Moderno**: Paleta de cores RGB personalizadas
- **Navegação Intuitiva**: Menu numerado com opções claras
- **Multiplataforma**: Scripts para Windows (`.bat`) e Linux/macOS (`.sh`)
- **Automação Completa**: Verifica pré-requisitos, compila, testa e executa

#### Screenshots da Interface CLI

**Tela de Boas-Vindas:**

![CLI Welcome](doc/images/UI-UX_CLI_Welcome_2025-12-11_06h07m.png)

**Menu em Execução:**

![CLI Started](doc/images/UI-UX_CLI_Started_2025-12-11_06h10m.png)

**Conclusão de Tarefa:**

![CLI Finished](doc/images/UI-UX_CLI_Finished_2025-12-11_06h13m.png)

---

### Interface Gráfica Swing

Aplicação desktop com tema escuro profissional para gerenciamento de entregas e cálculo de fretes.

#### Características
- **Tema Dark Mode**: Esquema de cores elegante
- **Layout Responsivo**: Organização intuitiva
- **Validações em Tempo Real**: Feedback imediato
- **Separação de Responsabilidades**: UI isolada da lógica de negócio

#### Como Usar

**Preencher Dados:**
- **Destinatário**: Nome completo
- **Endereço**: Endereço completo de entrega
- **Peso (kg)**: Peso da encomenda
- **Tipo de Frete**: Expresso, Padrão ou Econômico

**Ações:**
- **Calcular Frete**: Processa o cálculo
- **Gerar Etiqueta**: Cria etiqueta completa
- **Limpar**: Reseta todos os campos

#### Screenshot da Interface Swing

**Teste de Uso:**

![Swing UI Test](doc/images/UI-UX_TesteUso_2025-12-11_06h43m.png)

*Interface Swing demonstrando cálculo de frete e geração de etiqueta*

---

### 📊 Relatórios de Cobertura JaCoCo

O projeto utiliza **JaCoCo** para análise de cobertura de testes.

#### Métricas Alcançadas
- **Linhas**: ~95%
- **Classes**: 100%
- **Métodos**: ~93%
- **Branches**: ~90%

#### Como Gerar

**Via Menu CLI (Recomendado):**
```bash
run.bat  # ou ./run.sh
```
Escolha a opção **[2] - Testes e Cobertura**

**Via Maven:**
```bash
mvn clean test
mvn jacoco:report
```

Relatório disponível em: `target/site/jacoco/index.html`

#### Screenshot do Relatório JaCoCo

**Relatório de Cobertura:**

![JaCoCo Report](doc/images/JaCoCo_2025-12-09_06h01m.png)

*Relatório JaCoCo mostrando cobertura de aproximadamente 95%*

---

## 📂 Estrutura do Projeto

```
clean-codeDR2_AT/
│
├── 📂 .claude/
│   ├── 📄 SystemPromptDR2-AT.md
│   ├── 📄 ExerciciosRubricasCleanCodeAT.md
│   └── 📂 DocumentosAulas/
│
├── 📂 src/
│   ├── 📂 main/
│   │   └── 📂 java/
│   │       └── 📂 br/com/logistica/
│   │           ├── 📂 domain/
│   │           │   └── 🖥️ Entrega.java
│   │           ├── 📂 exception/
│   │           │   ├── 🖥️ DadosInvalidosException.java
│   │           │   └── 🖥️ TipoFreteInvalidoException.java
│   │           ├── 📂 strategy/
│   │           │   ├── 🖥️ CalculadoraFrete.java
│   │           │   ├── 🖥️ FreteExpresso.java
│   │           │   ├── 🖥️ FretePadrao.java
│   │           │   └── 🖥️ FreteEconomico.java
│   │           ├── 📂 factory/
│   │           │   └── 🖥️ CalculadoraFreteFactory.java
│   │           ├── 📂 service/
│   │           │   └── 🖥️ EtiquetaService.java
│   │           └── 📂 ui/
│   │               └── 🖥️ SistemaLogisticaUI.java
│   │
│   └── 📂 test/
│       └── 📂 java/
│           └── 📂 br/com/logistica/
│               ├── 📂 domain/
│               │   └── 🧪 EntregaTest.java
│               ├── 📂 strategy/
│               │   ├── 🧪 FreteExpressoTest.java
│               │   ├── 🧪 FretePadraoTest.java
│               │   └── 🧪 FreteEconomicoTest.java
│               └── 📂 service/
│                   └── 🧪 EtiquetaServiceTest.java
│
├── 📂 doc/
│   ├── 📄 DOCUMENTACAO_AT.md
│   ├── 📄 EXECUTAR.md
│   ├── 📄 TESTES_COBERTURA.md
│   └── 📂 images/
│       ├── 🖼️ card.svg
│       ├── 📊 JaCoCo_2025-12-09_06h01m.png
│       ├── 🖥️ UI-UX_CLI_Welcome_2025-12-11_06h07m.png
│       ├── 🖥️ UI-UX_CLI_Started_2025-12-11_06h10m.png
│       ├── 🖥️ UI-UX_CLI_Finished_2025-12-11_06h13m.png
│       └── 🖥️ UI-UX_TesteUso_2025-12-11_06h43m.png
│
├── 📄 pom.xml
├── 📄 README.md
├── 📄 LICENSE
└── 📄 .gitignore
```

---

## 💡 Decisões Técnicas

### 1. Classe Entrega Imutável

**Decisão**: Tornar `Entrega` imutável com validações no construtor.

**Justificativa**:
- Objetos sempre válidos (Fail-Fast)
- Thread-safe por design
- Previsibilidade e confiabilidade
- Facilita raciocínio sobre o código

**Implementação**:
```java
public final class Entrega {
    private final String destinatario;
    private final String endereco;
    private final double pesoEmKg;

    public Entrega(String destinatario, String endereco, double pesoEmKg) {
        validarDestinatario(destinatario);
        validarEndereco(endereco);
        validarPeso(pesoEmKg);

        this.destinatario = destinatario;
        this.endereco = endereco;
        this.pesoEmKg = pesoEmKg;
    }
}
```

### 2. Strategy Pattern para Cálculo de Frete

**Decisão**: Usar Strategy em vez de if-else.

**Vantagens**:
- ✅ Adicionar novos fretes sem modificar código existente (OCP)
- ✅ Cada estratégia testada isoladamente
- ✅ Eliminação de condicionais complexas
- ✅ Facilita manutenção e extensão

**Trade-off**:
- ❌ Maior número de classes
- ✅ Mas cada classe é simples e coesa

### 3. Factory Pattern

**Decisão**: Centralizar criação de calculadoras.

**Benefícios**:
- Encapsula lógica de criação
- Permite registro dinâmico de novas estratégias
- Validação centralizada de tipos de frete
- Facilita testes com mocks

### 4. Dependency Injection

**Decisão**: Injetar dependências via construtor.

**Razões**:
- Torna dependências explícitas
- Facilita testes unitários
- Reduz acoplamento
- Promove reutilização

### 5. Exceções Personalizadas

**Decisão**: Criar exceções específicas do domínio.

**Motivo**:
- Mensagens de erro claras e contextualizadas
- Facilita tratamento específico
- Melhora debugging
- Documenta falhas possíveis

### 6. UI Dark Theme Moderna

**Decisão**: Interface Swing customizada com tema escuro.

**Escolha**:
- Swing nativo (sem dependências externas)
- Cores profissionais e modernas
- Layout responsivo e intuitivo
- Feedback visual claro

---

## 📖 Documentação Completa

### Documentação Técnica

- **[📘 Documentação Técnica (DOCUMENTACAO_AT.md)](doc/DOCUMENTACAO_AT.md)**
  - Análise crítica do código legado (8 problemas identificados)
  - Descrição detalhada das abstrações criadas
  - Contratos de validação e tratamento de erros
  - Boas práticas de nomenclatura e decisões de design
  - Organização de pacotes e arquitetura em camadas
  - Raciocínio de testes com partições e limites
  - Exemplos de extensão futura (OCP)
  - Comparação antes/depois
  - Referências bibliográficas

### Guias de Uso

- **[🚀 Como Executar (EXECUTAR.md)](doc/EXECUTAR.md)**
  - Pré-requisitos e verificação de instalação
  - Comandos de compilação e execução
  - Opções de execução (Maven, JAR, IDE)
  - Exemplos de uso da aplicação
  - Validações implementadas
  - Troubleshooting

- **[🧪 Testes e Cobertura (TESTES_COBERTURA.md)](doc/TESTES_COBERTURA.md)**
  - Estratégia de testes (50 testes, ~95% cobertura)
  - Estrutura de testes por camada
  - Comandos de execução de testes
  - Relatórios de cobertura com JaCoCo
  - Técnicas de particionamento aplicadas
  - Boas práticas de testes
  - Integração com CI/CD

---

<div align="center">

**Desenvolvido como Assessment da disciplina de **Engenharia de Software** com foco em Clean Code e refatoração profissional.** 🧼✨

[![Java](https://img.shields.io/badge/Made%20with-Java-orange?logo=openjdk)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Built%20with-Maven-blue?logo=apache-maven)](https://maven.apache.org/)
[![JUnit](https://img.shields.io/badge/Tested%20with-JUnit-green?logo=junit5&logoColor=white)](https://junit.org/junit5/)

<img src="doc/images/card.svg" width="360" alt="André Luis Becker - Software Engineer" />

*Instituto Infnet - Engenharia de Software - 2025.*

**⭐ Se este projeto foi útil, considere dar uma estrela!**

E presentar um ☕ para *André Luis Becker*. 

[![MIT License](https://img.shields.io/badge/License-MIT-green.svg?logo=readme&logoColor=white)](LICENSE)

</div>