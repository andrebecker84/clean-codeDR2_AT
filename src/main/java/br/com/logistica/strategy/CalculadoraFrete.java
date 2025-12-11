package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;

/**
 * Interface que define o contrato para cálculo de frete.
 * Implementa o padrão Strategy para permitir diferentes estratégias de cálculo.
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public interface CalculadoraFrete {

    /**
     * Calcula o valor do frete para uma entrega.
     * 
     * @param entrega a entrega para a qual o frete será calculado
     * @return o valor do frete calculado
     * @throws IllegalArgumentException se a entrega for nula
     */
    double calcular(Entrega entrega);

    /**
     * Retorna o tipo de frete desta calculadora.
     * 
     * @return o identificador do tipo de frete (ex: "EXPRESSO", "PADRAO",
     *         "ECONOMICO")
     */
    String getTipoFrete();

    /**
     * Retorna uma descrição legível do tipo de frete.
     * 
     * @return a descrição do tipo de frete para exibição ao usuário
     */
    String getDescricao();
}