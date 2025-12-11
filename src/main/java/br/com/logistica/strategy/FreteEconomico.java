package br.com.logistica.strategy;

import br.com.logistica.domain.Entrega;

/**
 * Implementação da estratégia de cálculo de frete econômico.
 * 
 * <p>
 * Esta estratégia oferece frete grátis para pacotes leves (abaixo de 2kg)
 * e aplica um desconto fixo para pacotes mais pesados.
 * </p>
 * 
 * <p>
 * Fórmula: (peso × 1.1) - 5.0, ou R$ 0,00 se peso &lt; 2kg
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class FreteEconomico implements CalculadoraFrete {

    private static final double TAXA_POR_KG = 1.1;
    private static final double DESCONTO = 5.0;
    private static final double PESO_LIMITE_FRETE_GRATIS = 2.0;

    @Override
    public double calcular(Entrega entrega) {
        if (isFreteGratis(entrega)) {
            return 0.0;
        }
        return Math.max(0, entrega.getPesoEmKg() * TAXA_POR_KG - DESCONTO);
    }

    @Override
    public String getTipoFrete() {
        return "ECONOMICO";
    }

    @Override
    public String getDescricao() {
        return "Entrega econômica com desconto fixo (frete grátis para pacotes leves)";
    }

    private boolean isFreteGratis(Entrega entrega) {
        return entrega.getPesoEmKg() < PESO_LIMITE_FRETE_GRATIS;
    }
}