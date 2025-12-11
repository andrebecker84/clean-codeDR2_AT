package br.com.logistica.domain;

import br.com.logistica.exception.DadosInvalidosException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class EntregaTest {

    @Test
    @DisplayName("Deve criar entrega com dados válidos")
    void deveCriarEntregaComDadosValidos() {
        Entrega entrega = new Entrega("João Silva", "Rua A, 123", 10.5);

        assertEquals("João Silva", entrega.getDestinatario());
        assertEquals("Rua A, 123", entrega.getEndereco());
        assertEquals(10.5, entrega.getPesoEmKg());
    }

    @Test
    @DisplayName("Deve lançar exceção quando destinatário for nulo")
    void deveLancarExcecaoQuandoDestinatarioNulo() {
        DadosInvalidosException exception = assertThrows(
            DadosInvalidosException.class,
            () -> new Entrega(null, "Rua A, 123", 10.5)
        );

        assertEquals("O destinatário não pode ser nulo ou vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando destinatário for vazio")
    void deveLancarExcecaoQuandoDestinatarioVazio() {
        DadosInvalidosException exception = assertThrows(
            DadosInvalidosException.class,
            () -> new Entrega("   ", "Rua A, 123", 10.5)
        );

        assertEquals("O destinatário não pode ser nulo ou vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando endereço for nulo")
    void deveLancarExcecaoQuandoEnderecoNulo() {
        DadosInvalidosException exception = assertThrows(
            DadosInvalidosException.class,
            () -> new Entrega("João Silva", null, 10.5)
        );

        assertEquals("O endereço não pode ser nulo ou vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando peso for zero")
    void deveLancarExcecaoQuandoPesoZero() {
        DadosInvalidosException exception = assertThrows(
            DadosInvalidosException.class,
            () -> new Entrega("João Silva", "Rua A, 123", 0)
        );

        assertEquals("O peso deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando peso for negativo")
    void deveLancarExcecaoQuandoPesoNegativo() {
        DadosInvalidosException exception = assertThrows(
            DadosInvalidosException.class,
            () -> new Entrega("João Silva", "Rua A, 123", -5)
        );

        assertEquals("O peso deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando peso exceder limite")
    void deveLancarExcecaoQuandoPesoExcederLimite() {
        DadosInvalidosException exception = assertThrows(
            DadosInvalidosException.class,
            () -> new Entrega("João Silva", "Rua A, 123", 1001)
        );

        assertEquals("O peso não pode exceder 1000kg", exception.getMessage());
    }

    @Test
    @DisplayName("Deve criar nova entrega com peso ajustado mantendo imutabilidade")
    void deveCriarNovaEntregaComPesoAjustado() {
        Entrega original = new Entrega("João Silva", "Rua A, 123", 10.5);
        Entrega ajustada = original.comPesoAjustado(15.0);

        assertEquals(10.5, original.getPesoEmKg());
        assertEquals(15.0, ajustada.getPesoEmKg());
        assertEquals("João Silva", ajustada.getDestinatario());
        assertEquals("Rua A, 123", ajustada.getEndereco());
    }
}