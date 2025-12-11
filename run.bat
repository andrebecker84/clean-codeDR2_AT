@echo off
chcp 65001 >nul
cls

REM ===============================================
REM   Sistema de Logística Clean Code - Menu
REM   Versão 2.4 - Modern CLI Interface with Colors
REM ===============================================

REM Habilita suporte a cores ANSI (Windows 10+)
reg add HKCU\Console /v VirtualTerminalLevel /t REG_DWORD /d 1 /f >nul 2>&1

:MENU
chcp 65001 >nul
cls

REM Obtém e trunca o diretório atual
set "CURRENT_DIR=%CD%"
set "TRUNCATED_DIR=%CURRENT_DIR%"
setlocal enabledelayedexpansion
if defined CURRENT_DIR (
    if "!CURRENT_DIR:~60!" NEQ "" (
        set "TRUNCATED_DIR=...!CURRENT_DIR:~-60!"
    )
)

REM Captura o diretório antes de mostrar o menu
set "DISPLAY_DIR=%TRUNCATED_DIR%"
endlocal & set "DISPLAY_DIR=%DISPLAY_DIR%"

REM Define cores ANSI usando ESC
for /F %%a in ('echo prompt $E ^| cmd') do set "ESC=%%a"

REM ═══════════════════════════════════════════════════════════════
REM   Aura Theme Color Palette - RGB ANSI Codes
REM ═══════════════════════════════════════════════════════════════
REM Purple colors
set "PURPLE=%ESC%[38;2;162;119;255m"
set "PURPLE_BOLD=%ESC%[1;38;2;162;119;255m"
set "PURPLE_DARK_SOFT=%ESC%[38;2;132;100;198m"
set "PURPLE_DARK=%ESC%[38;2;61;55;94m"
set "PURPLE_DARK_PLUS=%ESC%[38;2;41;38;60m"

REM Green colors
set "GREEN=%ESC%[38;2;97;255;202m"
set "GREEN2=%ESC%[38;2;84;197;159m"
set "GREEN_BOLD=%ESC%[1;38;2;97;255;202m"
set "GREEN_DARK_SOFT=%ESC%[38;2;42;99;80m"

REM Orange colors
set "ORANGE=%ESC%[38;2;255;202;133m"
set "ORANGE_BOLD=%ESC%[1;38;2;255;202;133m"
set "ORANGE_DARK_SOFT=%ESC%[38;2;199;160;111m"

REM Pink colors
set "PINK=%ESC%[38;2;246;148;255m"
set "PINK_BOLD=%ESC%[1;38;2;246;148;255m"
set "PINK_DARK_SOFT=%ESC%[38;2;193;122;200m"

REM Blue colors
set "BLUE=%ESC%[38;2;130;226;255m"
set "BLUE_BOLD=%ESC%[1;38;2;130;226;255m"
set "BLUE_DARK_SOFT=%ESC%[38;2;108;178;199m"

REM Red colors
set "RED=%ESC%[38;2;255;103;103m"
set "RED_BOLD=%ESC%[1;38;2;255;103;103m"
set "RED_DARK_SOFT=%ESC%[38;2;197;88;88m"

REM Neutral colors
set "WHITE=%ESC%[38;2;237;236;238m"
set "WHITE_BOLD=%ESC%[1;38;2;237;236;238m"
set "WHITE_DARK_SOFT=%ESC%[38;2;189;189;189m"
set "GRAY=%ESC%[38;2;109;109;109m"
set "GRAY_BOLD=%ESC%[1;38;2;109;109;109m"
set "BLACK=%ESC%[38;2;21;20;27m"

REM Legacy compatibility (mantém nomes antigos)
set "CYAN=%BLUE%"
set "CYAN_BOLD=%BLUE_BOLD%"
set "YELLOW=%ORANGE%"

REM Reset
set "RESET=%ESC%[0m"

REM Reaplica UTF-8 após definir cores
chcp 65001 >nul

echo.
echo %GREEN2%╭─── Sistema de Logística %GRAY%· v1.0.0 ·%GREEN2% by André L. Becker © 2025%RESET%%GREEN2% ──────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                 %RESET%%GREEN_DARK_SOFT%│ %GREEN%Refatoração Clean Code%RESET%               %GREEN2%│%RESET%
echo %GREEN2%│                %WHITE%Bem-vindo ao Sistema de Logística!               %RESET%%GREEN_DARK_SOFT%│  %WHITE%· Design Patterns Aplicados%RESET%         %GREEN2%│%RESET%
echo %GREEN2%│                                                                 %RESET%%GREEN_DARK_SOFT%│  %WHITE%· Princípios SOLID%RESET%                  %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%                   ▄█████████████████▄                         %RESET%%GREEN_DARK_SOFT%│ ────────────────────────────────────%RESET% %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%             ░░░░░░▒▒▒▒▒▒▒███████████████▇▄                    %RESET%%GREEN_DARK_SOFT%│ %GREEN2%Opções Disponíveis:%RESET%                  %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%                   █████████████████████████▄                  %RESET%%GREEN_DARK_SOFT%│                                      %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%             ░░░░░░▒▒▒▒███████████████▌    ▀██▄                %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 1 %RESET% %GRAY%→  🖥️   Abrir Interface Gráfica   %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%                   ███████████████████▌      ███               %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 2 %RESET% %GRAY%→  🧪   Testes e Cobertura        %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%             ░░░░░░▒▒███████████████████████████               %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 3 %RESET% %GRAY%→  📦   Compilar Projeto          %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%                   ▀█████▀  ▀██████████▀  ▀████▀               %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 4 %RESET% %GRAY%→%PINK_DARK_SOFT%   ⌫  Limpar Build%RESET%              %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%                       ▀█▄  ▄█▀      ▀█▄  ▄█▀                  %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 5 %RESET% %GRAY%→  📚   Gerar JavaDoc             %GREEN2%│%RESET%
echo %GREEN2%│ %RESET% %GREEN2%                        ▀████▀        ▀████▀                   %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 6 %RESET% %GRAY%→  📊   Abrir Relatórios JaCoCo   %GREEN2%│%RESET%
echo %GREEN2%│                                                                 %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 7 %RESET% %GRAY%→  📖   Documentação              %GREEN2%│%RESET%
echo %GREEN2%│%GRAY%                        Clean Code System                        %RESET%%GREEN_DARK_SOFT%│ %WHITE_BOLD% 8 %RESET% %GRAY%→%BLUE%   ✔  Verificar Sistema%RESET%         %GREEN2%│%RESET%
echo %GREEN2%│%GRAY%                  Java 21 · Maven 3.8+ · JUnit 5                 %RESET%%GREEN_DARK_SOFT%│ %RED% 0 %RESET% %GRAY%→%RED%   ✖  Sair%RESET%                      %GREEN2%│%RESET%
echo %GREEN2%│%PURPLE_DARK_SOFT% %DISPLAY_DIR% %RESET%%GREEN_DARK_SOFT%│                                      %GREEN2%│
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK% 💬  Digite o número da opção desejada%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
<nul set /p "=%GREEN_BOLD% ⌨ ↳ %WHITE%" & set /p opcao= ""


REM Remove espaços da entrada
set "opcao=%opcao: =%"
%RESET%
if "%opcao%"=="1" goto EXECUTAR_UI
if "%opcao%"=="2" goto EXECUTAR_TESTES
if "%opcao%"=="3" goto COMPILAR
if "%opcao%"=="4" goto LIMPAR
if "%opcao%"=="5" goto JAVADOC
if "%opcao%"=="6" goto ABRIR_RELATORIO
if "%opcao%"=="7" goto ABRIR_DOCS
if "%opcao%"=="8" goto VERIFICAR_PREREQ
if "%opcao%"=="0" goto FIM
echo.
echo   ⚠️  Opção inválida! Tente novamente...
timeout /t 2 >nul
goto MENU

:VERIFICAR_PREREQ
chcp 65001 >nul
cls
echo.
echo %GREEN2%╭─── Verificando Pré-requisitos ─────────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   🩺  Checando ambiente de desenvolvimento...                                                           │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

REM Verifica Java
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ Java NÃO encontrado!
    echo      Baixe em: https://adoptium.net/
    chcp 65001 >nul
) else (
    echo   ✅ Java encontrado:
    for /f "delims=" %%i in ('java -version 2^>^&1 ^| findstr "version"') do echo      %%i
)
echo.
chcp 65001 >nul

REM Verifica Maven
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ Maven NÃO encontrado!
    echo      Baixe em: https://maven.apache.org/download.cgi
) else (
    echo   ✅ Maven encontrado:
    for /f "delims=" %%i in ('mvn -version 2^>^&1 ^| findstr "Apache Maven"') do echo      %%i
)
chcp 65001 >nul
echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
pause
chcp 65001 >nul
goto MENU

:EXECUTAR_UI
cls
echo.
echo %GREEN2%╭─── Executando Interface Gráfica ───────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   ⌛  Iniciando aplicação Swing com tema escuro customizado...                                          │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

REM Verifica Maven
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ [ERRO] Maven não encontrado!
    echo      Instale o Maven: https://maven.apache.org/download.cgi
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
    goto MENU
)

echo   📦  Compilando o projeto...
echo.
call mvn clean compile -q
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ [ERRO] Falha na compilação!
    echo      Execute 'mvn compile' para ver os detalhes.
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
    goto MENU
)

echo   🚀  Iniciando aplicação...
call mvn exec:java -Dexec.mainClass="br.com.logistica.ui.SistemaLogisticaUI" -q

echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
pause
goto MENU

:EXECUTAR_TESTES
cls
echo.
echo %GREEN2%╭─── Executando Testes com Cobertura ────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   ⌛  Executando suite de testes JUnit 5 com análise de cobertura JaCoCo...                             │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

REM Verifica Maven
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ [ERRO] Maven não encontrado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
    goto MENU
)

echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  🧹  Limpando builds anteriores...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn clean -q

echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  🧪  Executando testes com cobertura JaCoCo...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn test

echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  📊  Gerando relatório de cobertura...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn jacoco:report

if exist target\site\jacoco\index.html (
    echo.
    echo   ✅ [SUCESSO] Relatório de cobertura gerado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    set /p ABRIR="  Deseja abrir o relatório agora? (S/N): "
    if /i "%ABRIR%"=="S" (
        start target\site\jacoco\index.html
    )
)

echo.
pause
goto MENU

:COMPILAR
cls
echo.
echo %GREEN2%╭─── Compilando Projeto ─────────────────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   ⌛  Compilando código-fonte e gerando artefatos...                                                    │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ [ERRO] Maven não encontrado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
    goto MENU
)

echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  📦  Compilando o projeto...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn clean compile

echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  📦  Empacotando JAR...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn package -DskipTests

if exist target\sistema-logistica-clean-1.0.0.jar (
    echo.
    echo   ✅ [SUCESSO] JAR gerado em: target\sistema-logistica-clean-1.0.0.jar
)

echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
pause
goto MENU

:LIMPAR
cls
echo.
echo %GREEN2%╭─── Limpando Build ─────────────────────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   ⌛  Removendo artefatos de compilação e build...                                                      │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ [ERRO] Maven não encontrado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
    goto MENU
)

echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  🧹  Removendo artefatos de build...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn clean

echo.
echo   ✅ [SUCESSO] Build limpo!
echo.
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
pause
goto MENU

:JAVADOC
cls
echo.
echo %GREEN2%╭─── Gerando Documentação JavaDoc ───────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   ✏️  Gerando documentação técnica do código...                                                         │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ [ERRO] Maven não encontrado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
    goto MENU
)

echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo %BLACK%  📚  Gerando JavaDoc...%RESET%
echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
echo.
call mvn javadoc:javadoc

if exist target\site\apidocs\index.html (
    echo.
    echo   ✅ [SUCESSO] JavaDoc gerado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    set /p ABRIR="  Deseja abrir a documentação? (S/N): "
    if /i "%ABRIR%"=="S" (
        start target\site\apidocs\index.html
    )
) else (
    echo.
    echo   ⚠️  [AVISO] JavaDoc não foi gerado completamente.
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
)

echo.
pause
goto MENU

:ABRIR_RELATORIO
cls
echo.
echo %GREEN2%╭─── Abrindo Relatório de Cobertura ─────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   🌐  Abrindo relatório JaCoCo no navegador...                                                          │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

if exist target\site\jacoco\index.html (
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    echo %BLACK%  📊 Abrindo relatório...%RESET%
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    echo.
    set /p ABRIR="  Deseja abrir o relatório agora? (S/N): "

    rem --- compara só o primeiro caractere digitado ---
    if /i "%ABRIR:~0,1%"=="S" (
        start target\site\jacoco\index.html
        echo.
        echo ✅ [SUCESSO] Relatório de cobertura aberto!
        echo.
        echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    )

    echo.
    pause
) else (
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    echo %BLACK%  ❌ [ERRO] Relatório não encontrado!%RESET%
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    echo.
    echo  %ORANGE_DARK_SOFT%⚠️  Execute testes primeiro... %WHITE%Favor escolha opção %GREEN%2%GRAY%.%RESET%
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
)

goto MENU


:ABRIR_DOCS
cls
echo.
echo %GREEN2%╭─── Abrindo Documentação ───────────────────────────────────────────────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%│   ⌛  Abrindo documentação completa do relatório de desenvolvimento do Assessment...                    │%RESET%
echo %GREEN2%│                                                                                                        │%RESET%
echo %GREEN2%╰────────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.

if exist doc\DOCUMENTACAO_AT.md (
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    echo %BLACK%  📖  Abrindo doc\DOCUMENTACAO_AT.md...%RESET%
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    start doc\DOCUMENTACAO_AT.md
    echo.
    echo   ✅ [SUCESSO] Documentação aberta!
    echo.
    pause
) else (
    echo   ❌ [ERRO] Arquivo doc\DOCUMENTACAO_AT.md não encontrado!
    echo.
    echo %PURPLE_DARK%──────────────────────────────────────────────────────────────────────────────────────────────────────────%RESET%
    pause
)

goto MENU

:FIM
cls
echo.
echo %GREEN2%╭─── Sistema de Logística %GRAY%· Clean Code ·%GREEN2% by André L. Becker © 2025 ─────────────────────────────────────╮%RESET%
echo %GREEN2%│                                                                                                       %GREEN2%│%RESET%
echo %GREEN2%│                           %GREEN%                     ▅      %GRAY%▖%RESET% %WHITE_BOLD%Até logo!%RESET%                                     %GREEN2%│%RESET%
echo %GREEN2%│                           %GREEN%                  ▗▛███▜▖ %GRAY%▖▘%RESET%                                                %GREEN2%│%RESET%
echo %GREEN2%│                           %GREEN%                ▜  █▄▄▄█                                                    %GREEN2%│%RESET%
echo %GREEN2%│                           %GREEN%                ▝▝▜█████▉▛▃                                                 %GREEN2%│%RESET%
echo %GREEN2%│                           %GREEN2%                    ▀██▀ %GREEN% ▀                                                 %GREEN2%│%RESET%
echo %GREEN2%│                           %GRAY%                 ▖ %BLUE_DARK_SOFT%▗▞▚▘ %GRAY% ▗▞▚▘%RESET%                                               %GREEN2%│%RESET%
echo %GREEN2%│                                                                                                       %GREEN2%│%RESET%
echo %GREEN2%│                                👋  %WHITE%Obrigado por usar o sistema !%RESET%                                       %GREEN2%│%RESET%
echo %GREEN2%╰───────────────────────────────────────────────────────────────────────────────────────────────────────╯%RESET%
echo.
timeout /t 2 >nul
exit /b 0