package br.com.logistica.factory;

import br.com.logistica.exception.TipoFreteInvalidoException;
import br.com.logistica.strategy.CalculadoraFrete;
import br.com.logistica.strategy.FreteEconomico;
import br.com.logistica.strategy.FreteExpresso;
import br.com.logistica.strategy.FretePadrao;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Fábrica responsável por criar e gerenciar instâncias de calculadoras de
 * frete.
 * Implementa o padrão Factory para centralizar a criação de estratégias de
 * cálculo.
 * 
 * <p>
 * Esta classe mantém um registro de todas as calculadoras disponíveis e
 * permite a adição dinâmica de novas estratégias de cálculo.
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class CalculadoraFreteFactory {

    private final Map<String, CalculadoraFrete> estrategias;

    /**
     * Construtor que inicializa a factory com as estratégias padrão.
     * Registra automaticamente as calculadoras: Expresso, Padrão e Econômico.
     */
    public CalculadoraFreteFactory() {
        this.estrategias = new HashMap<>();
        registrarEstrategiasPadrao();
    }

    private void registrarEstrategiasPadrao() {
        registrar(new FreteExpresso());
        registrar(new FretePadrao());
        registrar(new FreteEconomico());
    }

    /**
     * Registra uma nova calculadora de frete na factory.
     * 
     * @param calculadora a calculadora a ser registrada
     * @throws IllegalArgumentException se a calculadora for nula
     */
    public void registrar(CalculadoraFrete calculadora) {
        if (calculadora == null) {
            throw new IllegalArgumentException("A calculadora não pode ser nula");
        }
        estrategias.put(calculadora.getTipoFrete().toUpperCase(), calculadora);
    }

    /**
     * Obtém uma calculadora de frete pelo tipo especificado.
     * 
     * @param tipoFrete o tipo de frete desejado (case-insensitive)
     * @return a calculadora correspondente ao tipo solicitado
     * @throws TipoFreteInvalidoException se o tipo for nulo, vazio ou não suportado
     */
    public CalculadoraFrete obter(String tipoFrete) {
        if (tipoFrete == null || tipoFrete.trim().isEmpty()) {
            throw new TipoFreteInvalidoException("O tipo de frete não pode ser nulo ou vazio");
        }

        String tipoNormalizado = tipoFrete.trim().toUpperCase();
        CalculadoraFrete calculadora = estrategias.get(tipoNormalizado);

        if (calculadora == null) {
            throw new TipoFreteInvalidoException(
                    "Tipo de frete inválido ou não suportado: " + tipoFrete);
        }

        return calculadora;
    }

    /**
     * Lista todos os tipos de frete disponíveis.
     * 
     * @return conjunto com os identificadores de todos os tipos de frete
     *         registrados
     */
    public Set<String> listarTiposDisponiveis() {
        return estrategias.keySet();
    }

    /**
     * Verifica se um determinado tipo de frete é suportado.
     * 
     * @param tipoFrete o tipo de frete a ser verificado
     * @return true se o tipo é suportado, false caso contrário
     */
    public boolean suporta(String tipoFrete) {
        if (tipoFrete == null) {
            return false;
        }
        return estrategias.containsKey(tipoFrete.trim().toUpperCase());
    }
}