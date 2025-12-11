package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class FreteExpressoTest {

    private FreteExpresso freteExpresso;

    @BeforeEach
    void setUp() {
        freteExpresso = new FreteExpresso();
    }

    @Test
    @DisplayName("Deve calcular frete expresso corretamente")
    void deveCalcularFreteExpresso() {
        Entrega entrega = new Entrega("João Silva", "Rua A, 123", 10.0);
        double resultado = freteExpresso.calcular(entrega);

        assertEquals(25.0, resultado, 0.01);
    }

    @Test
    @DisplayName("Deve retornar tipo de frete correto")
    void deveRetornarTipoFreteCorreto() {
        assertEquals("EXPRESSO", freteExpresso.getTipoFrete());
    }

    @Test
    @DisplayName("Deve retornar descrição do frete")
    void deveRetornarDescricaoFrete() {
        assertNotNull(freteExpresso.getDescricao());
        assertFalse(freteExpresso.getDescricao().isEmpty());
    }

    @Test
    @DisplayName("Deve calcular frete para peso mínimo")
    void deveCalcularFreteParaPesoMinimo() {
        Entrega entrega = new Entrega("João Silva", "Rua A, 123", 0.5);
        double resultado = freteExpresso.calcular(entrega);

        assertEquals(10.75, resultado, 0.01);
    }

    @Test
    @DisplayName("Deve calcular frete para peso alto")
    void deveCalcularFreteParaPesoAlto() {
        Entrega entrega = new Entrega("João Silva", "Rua A, 123", 100.0);
        double resultado = freteExpresso.calcular(entrega);

        assertEquals(160.0, resultado, 0.01);
    }
}
