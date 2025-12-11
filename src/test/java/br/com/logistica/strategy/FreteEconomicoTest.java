package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class FreteEconomicoTest {

    private FreteEconomico freteEconomico;

    @BeforeEach
    void setUp() {
        freteEconomico = new FreteEconomico();
    }

    @Test
    @DisplayName("Deve calcular frete econômico corretamente")
    void deveCalcularFreteEconomico() {
        Entrega entrega = new Entrega("Pedro Costa", "Rua C, 789", 10.0);
        double resultado = freteEconomico.calcular(entrega);

        assertEquals(6.0, resultado, 0.01);
    }

    @Test
    @DisplayName("Deve retornar frete grátis para peso abaixo de 2kg")
    void deveRetornarFreteGratisParaPesoLeve() {
        Entrega entrega = new Entrega("Ana Lima", "Rua D, 321", 1.5);
        double resultado = freteEconomico.calcular(entrega);

        assertEquals(0.0, resultado, 0.01);
    }

    @Test
    @DisplayName("Deve retornar tipo de frete correto")
    void deveRetornarTipoFreteCorreto() {
        assertEquals("ECONOMICO", freteEconomico.getTipoFrete());
    }

    @Test
    @DisplayName("Deve garantir valor mínimo zero")
    void deveGarantirValorMinimoZero() {
        Entrega entrega = new Entrega("Cliente", "Endereço", 3.0);
        double resultado = freteEconomico.calcular(entrega);

        assertTrue(resultado >= 0);
    }

    @Test
    @DisplayName("Deve calcular desconto corretamente")
    void deveCalcularDescontoCorretamente() {
        Entrega entrega = new Entrega("Cliente", "Endereço", 10.0);
        double resultado = freteEconomico.calcular(entrega);

        assertEquals(6.0, resultado, 0.01);
    }
}