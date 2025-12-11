package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;

/**
 * Implementação da estratégia de cálculo de frete expresso.
 * 
 * <p>
 * Esta estratégia oferece entrega rápida com uma taxa fixa adicional
 * além do custo por quilograma.
 * </p>
 * 
 * <p>
 * Fórmula: (peso × 1.5) + 10.0
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class FreteExpresso implements CalculadoraFrete {

    private static final double TAXA_POR_KG = 1.5;
    private static final double TAXA_FIXA = 10.0;

    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPesoEmKg() * TAXA_POR_KG + TAXA_FIXA;
    }

    @Override
    public String getTipoFrete() {
        return "EXPRESSO";
    }

    @Override
    public String getDescricao() {
        return "Entrega rápida com taxa fixa adicional";
    }
}