package br.com.logistica;

import br.com.logistica.domain.Entrega;
import br.com.logistica.factory.CalculadoraFreteFactory;
import br.com.logistica.service.EtiquetaService;
import br.com.logistica.strategy.CalculadoraFrete;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de integração do sistema completo.
 * Verifica o funcionamento end-to-end de todas as camadas.
 */
class IntegracaoSistemaTest {

    private CalculadoraFreteFactory factory;

    @BeforeEach
    void setUp() {
        factory = new CalculadoraFreteFactory();
    }

    @Test
    @DisplayName("Integração: Criar entrega, calcular frete expresso e gerar etiqueta")
    void integracaoFreteExpressoCompleto() {
        // Arrange
        Entrega entrega = new Entrega("João Silva", "Rua das Flores, 123", 10.0);
        CalculadoraFrete calculadora = factory.obter("EXPRESSO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        double valorFrete = service.calcularValorFrete(entrega);
        String etiqueta = service.gerarEtiqueta(entrega);
        String resumo = service.gerarResumoPedido(entrega);

        // Assert
        assertEquals(25.0, valorFrete, 0.01);
        assertTrue(etiqueta.contains("João Silva"));
        assertTrue(etiqueta.contains("Rua das Flores, 123"));
        assertTrue(etiqueta.contains("EXPRESSO"));
        assertTrue(etiqueta.contains("25"));
        assertTrue(resumo.contains("João Silva"));
        assertTrue(resumo.contains("EXPRESSO"));
    }

    @Test
    @DisplayName("Integração: Frete padrão com peso médio")
    void integracaoFretePadraoCompleto() {
        // Arrange
        Entrega entrega = new Entrega("Maria Santos", "Av. Brasil, 456", 20.0);
        CalculadoraFrete calculadora = factory.obter("PADRAO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        double valorFrete = service.calcularValorFrete(entrega);
        String resumo = service.gerarResumoPedido(entrega);

        // Assert
        assertEquals(24.0, valorFrete, 0.01);
        assertTrue(resumo.contains("Maria Santos"));
        assertTrue(resumo.contains("PADRAO"));
        assertTrue(resumo.contains("24"));
    }

    @Test
    @DisplayName("Integração: Frete econômico com frete grátis")
    void integracaoFreteEconomicoGratis() {
        // Arrange
        Entrega entrega = new Entrega("Pedro Costa", "Rua Principal, 789", 1.5);
        CalculadoraFrete calculadora = factory.obter("ECONOMICO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        double valorFrete = service.calcularValorFrete(entrega);
        String etiqueta = service.gerarEtiqueta(entrega);

        // Assert
        assertEquals(0.0, valorFrete, 0.01);
        assertTrue(etiqueta.contains("Pedro Costa"));
        assertTrue(etiqueta.contains("ECONOMICO"));
        assertTrue(etiqueta.contains("0"));
    }

    @Test
    @DisplayName("Integração: Frete econômico com desconto")
    void integracaoFreteEconomicoComDesconto() {
        // Arrange
        Entrega entrega = new Entrega("Ana Lima", "Rua Secundária, 321", 15.0);
        CalculadoraFrete calculadora = factory.obter("ECONOMICO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        double valorFrete = service.calcularValorFrete(entrega);

        // Assert
        assertEquals(11.5, valorFrete, 0.01); // 15 * 1.1 - 5 = 11.5
    }

    @Test
    @DisplayName("Integração: Trocar estratégia de frete dinamicamente")
    void integracaoTrocarEstrategiaDinamicamente() {
        // Arrange
        Entrega entrega = new Entrega("Cliente Teste", "Endereço Teste", 10.0);

        // Act & Assert - Frete Expresso
        CalculadoraFrete calculadoraExpresso = factory.obter("EXPRESSO");
        EtiquetaService serviceExpresso = new EtiquetaService(calculadoraExpresso);
        assertEquals(25.0, serviceExpresso.calcularValorFrete(entrega), 0.01);

        // Act & Assert - Frete Padrão
        CalculadoraFrete calculadoraPadrao = factory.obter("PADRAO");
        EtiquetaService servicePadrao = new EtiquetaService(calculadoraPadrao);
        assertEquals(12.0, servicePadrao.calcularValorFrete(entrega), 0.01);

        // Act & Assert - Frete Econômico
        CalculadoraFrete calculadoraEconomico = factory.obter("ECONOMICO");
        EtiquetaService serviceEconomico = new EtiquetaService(calculadoraEconomico);
        assertEquals(6.0, serviceEconomico.calcularValorFrete(entrega), 0.01);
    }

    @Test
    @DisplayName("Integração: Entrega com peso ajustado mantém imutabilidade")
    void integracaoEntregaComPesoAjustadoMantémImutabilidade() {
        // Arrange
        Entrega entregaOriginal = new Entrega("Cliente", "Endereço", 10.0);
        CalculadoraFrete calculadora = factory.obter("EXPRESSO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        double valorOriginal = service.calcularValorFrete(entregaOriginal);
        Entrega entregaAjustada = entregaOriginal.comPesoAjustado(20.0);
        double valorAjustado = service.calcularValorFrete(entregaAjustada);

        // Assert
        assertEquals(10.0, entregaOriginal.getPesoEmKg());
        assertEquals(20.0, entregaAjustada.getPesoEmKg());
        assertEquals(25.0, valorOriginal, 0.01);
        assertEquals(40.0, valorAjustado, 0.01);
        assertNotSame(entregaOriginal, entregaAjustada);
    }

    @Test
    @DisplayName("Integração: Múltiplas entregas com mesma calculadora")
    void integracaoMultiplasEntregasMesmaCalculadora() {
        // Arrange
        CalculadoraFrete calculadora = factory.obter("PADRAO");
        EtiquetaService service = new EtiquetaService(calculadora);

        Entrega entrega1 = new Entrega("Cliente 1", "Endereço 1", 5.0);
        Entrega entrega2 = new Entrega("Cliente 2", "Endereço 2", 10.0);
        Entrega entrega3 = new Entrega("Cliente 3", "Endereço 3", 15.0);

        // Act
        double valor1 = service.calcularValorFrete(entrega1);
        double valor2 = service.calcularValorFrete(entrega2);
        double valor3 = service.calcularValorFrete(entrega3);

        // Assert
        assertEquals(6.0, valor1, 0.01);
        assertEquals(12.0, valor2, 0.01);
        assertEquals(18.0, valor3, 0.01);
    }

    @Test
    @DisplayName("Integração: Etiqueta contém todas as informações obrigatórias")
    void integracaoEtiquetaContemTodasInformacoes() {
        // Arrange
        Entrega entrega = new Entrega("Destinatário Completo", "Endereço Completo, 999", 25.5);
        CalculadoraFrete calculadora = factory.obter("EXPRESSO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        String etiqueta = service.gerarEtiqueta(entrega);

        // Assert - Verifica presença de todos os campos obrigatórios
        assertTrue(etiqueta.contains("Destinatário Completo"), "Deve conter destinatário");
        assertTrue(etiqueta.contains("Endereço Completo, 999"), "Deve conter endereço");
        assertTrue(etiqueta.contains("25.5") || etiqueta.contains("25,5"), "Deve conter peso");
        assertTrue(etiqueta.contains("EXPRESSO"), "Deve conter tipo de frete");
        assertTrue(etiqueta.contains("48.25") || etiqueta.contains("48,25"), "Deve conter valor do frete");
        assertTrue(etiqueta.contains("/"), "Deve conter data");
    }

    @Test
    @DisplayName("Integração: Sistema completo com todos os tipos de frete")
    void integracaoSistemaCompletoTodosTiposFrete() {
        // Arrange
        Entrega entregaLeve = new Entrega("Cliente Leve", "End 1", 1.0);
        Entrega entregaMedia = new Entrega("Cliente Média", "End 2", 10.0);
        Entrega entregaPesada = new Entrega("Cliente Pesada", "End 3", 50.0);

        // Act & Assert - Frete Expresso
        CalculadoraFrete expresso = factory.obter("EXPRESSO");
        EtiquetaService serviceExpresso = new EtiquetaService(expresso);
        assertEquals(11.5, serviceExpresso.calcularValorFrete(entregaLeve), 0.01);
        assertEquals(25.0, serviceExpresso.calcularValorFrete(entregaMedia), 0.01);
        assertEquals(85.0, serviceExpresso.calcularValorFrete(entregaPesada), 0.01);

        // Act & Assert - Frete Padrão
        CalculadoraFrete padrao = factory.obter("PADRAO");
        EtiquetaService servicePadrao = new EtiquetaService(padrao);
        assertEquals(1.2, servicePadrao.calcularValorFrete(entregaLeve), 0.01);
        assertEquals(12.0, servicePadrao.calcularValorFrete(entregaMedia), 0.01);
        assertEquals(60.0, servicePadrao.calcularValorFrete(entregaPesada), 0.01);

        // Act & Assert - Frete Econômico
        CalculadoraFrete economico = factory.obter("ECONOMICO");
        EtiquetaService serviceEconomico = new EtiquetaService(economico);
        assertEquals(0.0, serviceEconomico.calcularValorFrete(entregaLeve), 0.01); // Frete grátis
        assertEquals(6.0, serviceEconomico.calcularValorFrete(entregaMedia), 0.01);
        assertEquals(50.0, serviceEconomico.calcularValorFrete(entregaPesada), 0.01);
    }

    @Test
    @DisplayName("Integração: Factory suporta verificação de tipos disponíveis")
    void integracaoFactorySuportaVerificacaoTipos() {
        // Assert
        assertTrue(factory.suporta("EXPRESSO"));
        assertTrue(factory.suporta("PADRAO"));
        assertTrue(factory.suporta("ECONOMICO"));
        assertTrue(factory.suporta("expresso")); // Case insensitive
        assertFalse(factory.suporta("INVALIDO"));
        assertFalse(factory.suporta(null));

        assertEquals(3, factory.listarTiposDisponiveis().size());
    }

    @Test
    @DisplayName("Integração: Resumo de pedido é consistente com etiqueta")
    void integracaoResumoConsistenteComEtiqueta() {
        // Arrange
        Entrega entrega = new Entrega("Cliente Teste", "Endereço Teste", 12.0);
        CalculadoraFrete calculadora = factory.obter("PADRAO");
        EtiquetaService service = new EtiquetaService(calculadora);

        // Act
        String etiqueta = service.gerarEtiqueta(entrega);
        String resumo = service.gerarResumoPedido(entrega);
        double valorFrete = service.calcularValorFrete(entrega);

        // Assert
        assertTrue(etiqueta.contains("Cliente Teste"));
        assertTrue(resumo.contains("Cliente Teste"));
        assertTrue(etiqueta.contains("PADRAO"));
        assertTrue(resumo.contains("PADRAO"));

        // Verifica se o valor do frete está presente no resumo (aceita vírgula ou ponto)
        String valorComPonto = String.format("%.2f", valorFrete).replace(",", ".");
        String valorComVirgula = String.format("%.2f", valorFrete).replace(".", ",");
        assertTrue(resumo.contains(valorComPonto) || resumo.contains(valorComVirgula),
            "Resumo deve conter o valor do frete formatado: " + resumo);
    }
}