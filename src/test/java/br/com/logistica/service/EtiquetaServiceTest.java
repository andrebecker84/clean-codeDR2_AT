package br.com.logistica.service;

import br.com.logistica.domain.Entrega;
import br.com.logistica.strategy.CalculadoraFrete;
import br.com.logistica.strategy.FreteExpresso;
import br.com.logistica.strategy.FretePadrao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class EtiquetaServiceTest {

    @Test
    @DisplayName("Deve lançar exceção quando calculadora for nula")
    void deveLancarExcecaoQuandoCalculadoraNula() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new EtiquetaService(null)
        );

        assertEquals("A calculadora de frete não pode ser nula", exception.getMessage());
    }

    @Test
    @DisplayName("Deve gerar etiqueta com sucesso")
    void deveGerarEtiquetaComSucesso() {
        CalculadoraFrete calculadora = new FreteExpresso();
        EtiquetaService service = new EtiquetaService(calculadora);
        Entrega entrega = new Entrega("João Silva", "Rua A, 123", 10.0);

        String etiqueta = service.gerarEtiqueta(entrega);

        assertNotNull(etiqueta);
        assertTrue(etiqueta.contains("João Silva"));
        assertTrue(etiqueta.contains("Rua A, 123"));
        assertTrue(etiqueta.contains("EXPRESSO"));
    }

    @Test
    @DisplayName("Deve gerar resumo do pedido com sucesso")
    void deveGerarResumoPedidoComSucesso() {
        CalculadoraFrete calculadora = new FretePadrao();
        EtiquetaService service = new EtiquetaService(calculadora);
        Entrega entrega = new Entrega("Maria Santos", "Av. B, 456", 5.0);

        String resumo = service.gerarResumoPedido(entrega);

        assertNotNull(resumo);
        assertTrue(resumo.contains("Maria Santos"));
        assertTrue(resumo.contains("PADRAO"));
    }

    @Test
    @DisplayName("Deve calcular valor do frete corretamente")
    void deveCalcularValorFreteCorretamente() {
        CalculadoraFrete calculadora = new FreteExpresso();
        EtiquetaService service = new EtiquetaService(calculadora);
        Entrega entrega = new Entrega("Pedro Costa", "Rua C, 789", 10.0);

        double valor = service.calcularValorFrete(entrega);

        assertEquals(25.0, valor, 0.01);
    }

    @Test
    @DisplayName("Deve lançar exceção quando entrega for nula")
    void deveLancarExcecaoQuandoEntregaNula() {
        CalculadoraFrete calculadora = new FreteExpresso();
        EtiquetaService service = new EtiquetaService(calculadora);

        assertThrows(IllegalArgumentException.class, () -> service.gerarEtiqueta(null));
        assertThrows(IllegalArgumentException.class, () -> service.gerarResumoPedido(null));
        assertThrows(IllegalArgumentException.class, () -> service.calcularValorFrete(null));
    }

    @Test
    @DisplayName("Deve usar injeção de dependência corretamente")
    void deveUsarInjecaoDependenciaCorretamente() {
        CalculadoraFrete calculadora1 = new FreteExpresso();
        CalculadoraFrete calculadora2 = new FretePadrao();

        EtiquetaService service1 = new EtiquetaService(calculadora1);
        EtiquetaService service2 = new EtiquetaService(calculadora2);

        Entrega entrega = new Entrega("Cliente", "Endereço", 10.0);

        double valor1 = service1.calcularValorFrete(entrega);
        double valor2 = service2.calcularValorFrete(entrega);

        assertNotEquals(valor1, valor2);
    }
}