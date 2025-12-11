#!/bin/bash

# ===============================================
#   Sistema de Logística Clean Code - Menu
#   Versão 2.4 - Modern CLI Interface with Colors
# ===============================================

# ═══════════════════════════════════════════════════════════════
#   Aura Theme Color Palette - RGB ANSI Codes
# ═══════════════════════════════════════════════════════════════
# Purple colors
PURPLE='\033[38;2;162;119;255m'
PURPLE_BOLD='\033[1;38;2;162;119;255m'
PURPLE_DARK_SOFT='\033[38;2;132;100;198m'
PURPLE_DARK='\033[38;2;61;55;94m'
PURPLE_DARK_PLUS='\033[38;2;41;38;60m'

# Green colors
GREEN='\033[38;2;97;255;202m'
GREEN2='\033[38;2;84;197;159m'
GREEN_BOLD='\033[1;38;2;97;255;202m'
GREEN_DARK_SOFT='\033[38;2;42;99;80m'

# Orange colors
ORANGE='\033[38;2;255;202;133m'
ORANGE_BOLD='\033[1;38;2;255;202;133m'
ORANGE_DARK_SOFT='\033[38;2;199;160;111m'

# Pink colors
PINK='\033[38;2;246;148;255m'
PINK_BOLD='\033[1;38;2;246;148;255m'
PINK_DARK_SOFT='\033[38;2;193;122;200m'

# Blue colors
BLUE='\033[38;2;130;226;255m'
BLUE_BOLD='\033[1;38;2;130;226;255m'
BLUE_DARK_SOFT='\033[38;2;108;178;199m'

# Red colors
RED='\033[38;2;255;103;103m'
RED_BOLD='\033[1;38;2;255;103;103m'
RED_DARK_SOFT='\033[38;2;197;88;88m'

# Neutral colors
WHITE='\033[38;2;237;236;238m'
WHITE_BOLD='\033[1;38;2;237;236;238m'
WHITE_DARK_SOFT='\033[38;2;189;189;189m'
GRAY='\033[38;2;109;109;109m'
GRAY_BOLD='\033[1;38;2;109;109;109m'
BLACK='\033[38;2;21;20;27m'

# Legacy compatibility (mantém nomes antigos)
CYAN="$BLUE"
CYAN_BOLD="$BLUE_BOLD"
YELLOW="$ORANGE"

# Reset
RESET='\033[0m'

# Função para truncar diretório
get_truncated_path() {
    local max_len=60
    local current_path="$PWD"
    local path_len=${#current_path}

    if [ $path_len -le $max_len ]; then
        echo "$current_path"
    else
        echo "...${current_path: -$max_len}"
    fi
}

menu() {
    clear
    local truncated_path=$(get_truncated_path)
    echo ""
    echo -e "${GREEN2}╭─── Sistema de Logística ${GRAY}· v1.0.0 ·${GREEN2} by André L. Becker © 2025${RESET}${GREEN2} ──────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                 ${RESET}${GREEN_DARK_SOFT}│ ${GREEN}Refatoração Clean Code${RESET}               ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                ${WHITE}Bem-vindo ao Sistema de Logística!               ${RESET}${GREEN_DARK_SOFT}│  ${WHITE}· Design Patterns Aplicados${RESET}         ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                                                                 ${RESET}${GREEN_DARK_SOFT}│  ${WHITE}· Princípios SOLID${RESET}                  ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}                   ▄█████████████████▄                         ${RESET}${GREEN_DARK_SOFT}│ ────────────────────────────────────${RESET} ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}             ░░░░░░▒▒▒▒▒▒▒███████████████▇▄                    ${RESET}${GREEN_DARK_SOFT}│ ${GREEN2}Opções Disponíveis:${RESET}                  ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}                   █████████████████████████▄                  ${RESET}${GREEN_DARK_SOFT}│                                      ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}             ░░░░░░▒▒▒▒███████████████▌    ▀██▄                ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 1 ${RESET} ${GRAY}→  🖥️   Abrir Interface Gráfica   ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}                   ███████████████████▌      ███               ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 2 ${RESET} ${GRAY}→  🧪   Testes e Cobertura        ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}             ░░░░░░▒▒███████████████████████████               ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 3 ${RESET} ${GRAY}→  📦   Compilar Projeto          ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}                   ▀█████▀  ▀██████████▀  ▀████▀               ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 4 ${RESET} ${GRAY}→${PINK_DARK_SOFT}   ⌫  Limpar Build${RESET}              ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}                       ▀█▄  ▄█▀      ▀█▄  ▄█▀                  ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 5 ${RESET} ${GRAY}→  📚   Gerar JavaDoc             ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│ ${RESET} ${GREEN2}                        ▀████▀        ▀████▀                   ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 6 ${RESET} ${GRAY}→  📊   Abrir Relatórios JaCoCo   ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                                                                 ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 7 ${RESET} ${GRAY}→  📖   Documentação              ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│${GRAY}                        Clean Code System                        ${RESET}${GREEN_DARK_SOFT}│ ${WHITE_BOLD} 8 ${RESET} ${GRAY}→${BLUE}   ✔  Verificar Sistema${RESET}         ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│${GRAY}                  Java 21 · Maven 3.8+ · JUnit 5                 ${RESET}${GREEN_DARK_SOFT}│ ${RED} 0 ${RESET} ${GRAY}→${RED}   ✖  Sair${RESET}                      ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│${PURPLE_DARK_SOFT} ${truncated_path} ${RESET}${GREEN_DARK_SOFT}│                                      ${GREEN2}│"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK} 💬  Digite o número da opção desejada${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -ne "${GREEN_BOLD} ⌨ ↳ ${WHITE}" && read -r opcao
    echo -e "${RESET}"

    case $opcao in
        1) executar_ui ;;
        2) executar_testes ;;
        3) compilar ;;
        4) limpar ;;
        5) javadoc ;;
        6) abrir_relatorio ;;
        7) abrir_docs ;;
        8) verificar_prereq ;;
        0) sair ;;
        *)
            echo ""
            echo -e "  ⚠️  Opção inválida! Tente novamente..."
            sleep 2
            menu
            ;;
    esac
}

verificar_prereq() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Verificando Pré-requisitos ─────────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   🩺  Checando ambiente de desenvolvimento...                                                           │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    # Verifica Java
    if command -v java &> /dev/null; then
        echo -e "  ✅ Java encontrado:"
        java -version 2>&1 | head -1 | sed "s/^/     /"
    else
        echo -e "  ❌ Java NÃO encontrado!"
        echo -e "     Baixe em: https://adoptium.net/"
    fi
    echo ""

    # Verifica Maven
    if command -v mvn &> /dev/null; then
        echo -e "  ✅ Maven encontrado:"
        mvn -version 2>&1 | head -1 | sed "s/^/     /"
    else
        echo -e "  ❌ Maven NÃO encontrado!"
        echo -e "     Baixe em: https://maven.apache.org/download.cgi"
    fi
    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    read -r -p "Pressione ENTER para voltar..."
    menu
}

executar_ui() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Executando Interface Gráfica ───────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   ⌛  Iniciando aplicação Swing com tema escuro customizado...                                          │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    # Verifica Maven
    if ! command -v mvn &> /dev/null; then
        echo -e "  ❌ [ERRO] Maven não encontrado!"
        echo -e "     Instale o Maven: https://maven.apache.org/download.cgi"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
        menu
        return
    fi

    echo -e "  📦  Compilando o projeto..."
    echo ""
    mvn clean compile -q
    if [ $? -ne 0 ]; then
        echo -e "  ❌ [ERRO] Falha na compilação!"
        echo -e "     Execute 'mvn compile' para ver os detalhes."
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
        menu
        return
    fi

    echo -e "  🚀  Iniciando aplicação..."
    mvn exec:java -Dexec.mainClass="br.com.logistica.ui.SistemaLogisticaUI" -q

    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    read -r -p "Pressione ENTER para voltar..."
    menu
}

executar_testes() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Executando Testes com Cobertura ────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   ⌛  Executando suite de testes JUnit 5 com análise de cobertura JaCoCo...                             │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    # Verifica Maven
    if ! command -v mvn &> /dev/null; then
        echo -e "  ❌ [ERRO] Maven não encontrado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
        menu
        return
    fi

    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  🧹  Limpando builds anteriores...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn clean -q

    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  🧪  Executando testes com cobertura JaCoCo...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn test

    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  📊  Gerando relatório de cobertura...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn jacoco:report

    if [ -f "target/site/jacoco/index.html" ]; then
        echo ""
        echo -e "  ✅ [SUCESSO] Relatório de cobertura gerado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "  Deseja abrir o relatório agora? (S/N): " abrir
        if [[ $abrir =~ ^[Ss]$ ]]; then
            if [[ "$OSTYPE" == "darwin"* ]]; then
                open target/site/jacoco/index.html
            elif [[ "$OSTYPE" == "linux-gnu"* ]]; then
                xdg-open target/site/jacoco/index.html 2>/dev/null || \
                firefox target/site/jacoco/index.html 2>/dev/null || \
                google-chrome target/site/jacoco/index.html 2>/dev/null
            fi
        fi
    fi

    echo ""
    read -r -p "Pressione ENTER para voltar..."
    menu
}

compilar() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Compilando Projeto ─────────────────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   ⌛  Compilando código-fonte e gerando artefatos...                                                    │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    if ! command -v mvn &> /dev/null; then
        echo -e "  ❌ [ERRO] Maven não encontrado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
        menu
        return
    fi

    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  📦  Compilando o projeto...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn clean compile

    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  📦  Empacotando JAR...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn package -DskipTests

    if [ -f "target/sistema-logistica-clean-1.0.0.jar" ]; then
        echo ""
        echo -e "  ✅ [SUCESSO] JAR gerado em: target/sistema-logistica-clean-1.0.0.jar"
    fi

    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    read -r -p "Pressione ENTER para voltar..."
    menu
}

limpar() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Limpando Build ─────────────────────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   ⌛  Removendo artefatos de compilação e build...                                                      │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    if ! command -v mvn &> /dev/null; then
        echo -e "  ❌ [ERRO] Maven não encontrado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
        menu
        return
    fi

    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  🧹  Removendo artefatos de build...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn clean

    echo ""
    echo -e "  ✅ [SUCESSO] Build limpo!"
    echo ""
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    read -r -p "Pressione ENTER para voltar..."
    menu
}

javadoc() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Gerando Documentação JavaDoc ───────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   ✏️  Gerando documentação técnica do código...                                                         │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    if ! command -v mvn &> /dev/null; then
        echo -e "  ❌ [ERRO] Maven não encontrado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
        menu
        return
    fi

    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo -e "${BLACK}  📚  Gerando JavaDoc...${RESET}"
    echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    echo ""
    mvn javadoc:javadoc

    if [ -f "target/site/apidocs/index.html" ]; then
        echo ""
        echo -e "  ✅ [SUCESSO] JavaDoc gerado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "  Deseja abrir a documentação? (S/N): " abrir
        if [[ $abrir =~ ^[Ss]$ ]]; then
            if [[ "$OSTYPE" == "darwin"* ]]; then
                open target/site/apidocs/index.html
            elif [[ "$OSTYPE" == "linux-gnu"* ]]; then
                xdg-open target/site/apidocs/index.html 2>/dev/null
            fi
        fi
    else
        echo ""
        echo -e "  ⚠️  [AVISO] JavaDoc não foi gerado completamente."
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
    fi

    echo ""
    read -r -p "Pressione ENTER para voltar..."
    menu
}

abrir_relatorio() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Abrindo Relatório de Cobertura ─────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   🌐  Abrindo relatório JaCoCo no navegador...                                                          │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    if [ -f "target/site/jacoco/index.html" ]; then
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        echo -e "${BLACK}  📊 Abrindo relatório...${RESET}"
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        echo ""
        read -r -p "  Deseja abrir o relatório agora? (S/N): " abrir

        if [[ ${abrir:0:1} =~ ^[Ss]$ ]]; then
            if [[ "$OSTYPE" == "darwin"* ]]; then
                open target/site/jacoco/index.html
            elif [[ "$OSTYPE" == "linux-gnu"* ]]; then
                xdg-open target/site/jacoco/index.html 2>/dev/null
            fi
            echo ""
            echo -e "✅ [SUCESSO] Relatório de cobertura aberto!"
            echo ""
            echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        fi

        echo ""
        read -r -p "Pressione ENTER para voltar..."
    else
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        echo -e "${BLACK}  ❌ [ERRO] Relatório não encontrado!${RESET}"
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        echo ""
        echo -e " ${ORANGE_DARK_SOFT}⚠️  Execute testes primeiro... ${WHITE}Favor escolha opção ${GREEN}2${GRAY}.${RESET}"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
    fi

    menu
}

abrir_docs() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Abrindo Documentação ───────────────────────────────────────────────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}│   ⌛  Abrindo documentação completa do relatório de desenvolvimento do Assessment...                    │${RESET}"
    echo -e "${GREEN2}│                                                                                                        │${RESET}"
    echo -e "${GREEN2}╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""

    if [ -f "doc/DOCUMENTACAO_AT.md" ]; then
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        echo -e "${BLACK}  📖  Abrindo doc/DOCUMENTACAO_AT.md...${RESET}"
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        if [[ "$OSTYPE" == "darwin"* ]]; then
            open doc/DOCUMENTACAO_AT.md
        elif [[ "$OSTYPE" == "linux-gnu"* ]]; then
            xdg-open doc/DOCUMENTACAO_AT.md 2>/dev/null
        fi
        echo ""
        echo -e "  ✅ [SUCESSO] Documentação aberta!"
        echo ""
        read -r -p "Pressione ENTER para voltar..."
    else
        echo -e "  ❌ [ERRO] Arquivo doc/DOCUMENTACAO_AT.md não encontrado!"
        echo ""
        echo -e "${PURPLE_DARK}──────────────────────────────────────────────────────────────────────────────────────────────────────────${RESET}"
        read -r -p "Pressione ENTER para voltar..."
    fi

    menu
}

sair() {
    clear
    echo ""
    echo -e "${GREEN2}╭─── Sistema de Logística ${GRAY}· Clean Code ·${GREEN2} by André L. Becker © 2025 ─────────────────────────────────────╮${RESET}"
    echo -e "${GREEN2}│                                                                                                       ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                           ${GREEN}                     ▅      ${GRAY}▖${RESET} ${WHITE_BOLD}Até logo!${RESET}                                     ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                           ${GREEN}                  ▗▛███▜▖ ${GRAY}▖▘${RESET}                                                ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                           ${GREEN}                ▜  █▄▄▄█                                                    ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                           ${GREEN}                ▝▝▜█████▉▛▃                                                 ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                           ${GREEN2}                    ▀██▀ ${GREEN} ▀                                                 ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                           ${GRAY}                 ▖ ${BLUE_DARK_SOFT}▗▞▚▘ ${GRAY} ▗▞▚▘${RESET}                                               ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                                                                                                       ${GREEN2}│${RESET}"
    echo -e "${GREEN2}│                                👋  ${WHITE}Obrigado por usar o sistema !${RESET}                                       ${GREEN2}│${RESET}"
    echo -e "${GREEN2}╰───────────────────────────────────────────────────────────────────────────────────────────────────────╯${RESET}"
    echo ""
    sleep 2
    exit 0
}

# Início do script
menu
