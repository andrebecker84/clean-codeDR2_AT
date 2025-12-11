package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class FretePadraoTest {

    private FretePadrao fretePadrao;

    @BeforeEach
    void setUp() {
        fretePadrao = new FretePadrao();
    }

    @Test
    @DisplayName("Deve calcular frete padrão corretamente")
    void deveCalcularFretePadrao() {
        Entrega entrega = new Entrega("Maria Santos", "Av. B, 456", 10.0);
        double resultado = fretePadrao.calcular(entrega);

        assertEquals(12.0, resultado, 0.01);
    }

    @Test
    @DisplayName("Deve retornar tipo de frete correto")
    void deveRetornarTipoFreteCorreto() {
        assertEquals("PADRAO", fretePadrao.getTipoFrete());
    }

    @Test
    @DisplayName("Deve calcular frete para diferentes pesos")
    void deveCalcularFreteParaDiferentesPesos() {
        Entrega entrega1 = new Entrega("Cliente 1", "Endereço 1", 5.0);
        Entrega entrega2 = new Entrega("Cliente 2", "Endereço 2", 20.0);

        assertEquals(6.0, fretePadrao.calcular(entrega1), 0.01);
        assertEquals(24.0, fretePadrao.calcular(entrega2), 0.01);
    }
}