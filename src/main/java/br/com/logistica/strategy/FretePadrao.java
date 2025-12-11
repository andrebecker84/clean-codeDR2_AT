package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;

/**
 * Implementação da estratégia de cálculo de frete padrão.
 * 
 * <p>
 * Esta estratégia oferece entrega com prazo convencional
 * e custo baseado apenas no peso da encomenda.
 * </p>
 * 
 * <p>
 * Fórmula: peso × 1.2
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class FretePadrao implements CalculadoraFrete {

    private static final double TAXA_POR_KG = 1.2;

    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPesoEmKg() * TAXA_POR_KG;
    }

    @Override
    public String getTipoFrete() {
        return "PADRAO";
    }

    @Override
    public String getDescricao() {
        return "Entrega padrão com prazo convencional";
    }
}