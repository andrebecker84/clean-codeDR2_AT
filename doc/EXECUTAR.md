# 📦 Guia de Execução do Sistema de Logística Pro 2.1

Bem-vindo ao **Sistema de Gestão de Entregas - Clean Code Edition**!
Agora com suporte completo a interface integrada, cards de resultados e atalhos rápidos.

---

## 🔥 Novidades da Versão 2.1

- **Menu Integrado**: Navegue por Início, Arquivos e Configurações diretamente na aplicação.
- **Resultados em Cards**: Cada cálculo gera um cartão estilo "Pasta Suspensa". Clique neles para ver detalhes (Zoom).
- **Conectividade**: Acesse GitHub e LinkedIn direto da barra superior.

---

## 📋 Pré-requisitos

1.  **Java JDK 21+**
2.  **Maven 3.8+**

---

## ⚡ Como Rodar

### 🚀 Rodando Agora (Maven)

```powershell
mvn clean compile
mvn exec:java -Dexec.mainClass="br.com.logistica.ui.SistemaLogisticaUI"
```

### 📦 Criando Executável (JAR)

1.  Gere o JAR:
    ```bash
    mvn clean package -DskipTests
    ```
2.  Rode em qualquer lugar:
    ```bash
    java -jar target/sistema-logistica-clean-1.0.0.jar
    ```

---

## 🖥️ Como Usar a Nova Interface

### 1. Barra Superior (TopBar)

- **Navegação**: Use os botões _Início_, _Arquivos_ e _Configurações_ (ícone de engrenagem) para navegar.
- **Social**: Clique no ícone do gatinho (GitHub) ou no "in" (LinkedIn) para abrir seus perfis.

### 2. Área de Cálculo

1.  Preencha **Destinatário**, **Endereço** e **Peso**.
2.  Escolha o tipo de frete.
3.  Clique nos botões de ação (Calcular, Etiqueta, etc).

### 3. Painel de Resultados (Pastas Suspensas)

Ao invés de um texto corrido, agora você vê uma lista de **Cartões**.

- **Resumo**: Veja o título e hora da operação.
- **Detalhes**: **CLIQUE** em qualquer cartão para abrir o modo **ZOOM** (janela detalhada).

---

## ⚠️ Dúvidas Frequentes

**Onde estão os arquivos salvos?**
Esta versão armazena o histórico apenas em memória durante a execução. Use a opção "Arquivos" para futuras implementações de persistência.

**A tela pisca/lenta?**
O sistema tenta ativar aceleração OpenGL. Se houver problemas, atualize seus drivers de vídeo.

---

_Desenvolvido por André Becker - Engenharia de Software_
