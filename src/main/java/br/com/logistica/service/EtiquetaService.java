package br.com.logistica.service;

import br.com.logistica.domain.Entrega;
import br.com.logistica.strategy.CalculadoraFrete;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Serviço responsável pela geração de etiquetas e resumos de pedidos.
 * 
 * <p>
 * Esta classe utiliza uma calculadora de frete para determinar os valores
 * e formatar as informações de entrega de forma padronizada.
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class EtiquetaService {

    private final CalculadoraFrete calculadora;
    private final DateTimeFormatter formatadorData;

    /**
     * Construtor que inicializa o serviço com uma calculadora de frete.
     * 
     * @param calculadora a calculadora de frete a ser utilizada
     * @throws IllegalArgumentException se a calculadora for nula
     */
    public EtiquetaService(CalculadoraFrete calculadora) {
        if (calculadora == null) {
            throw new IllegalArgumentException("A calculadora de frete não pode ser nula");
        }
        this.calculadora = calculadora;
        this.formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    }

    /**
     * Gera uma etiqueta formatada para impressão.
     * 
     * @param entrega a entrega para a qual a etiqueta será gerada
     * @return string formatada contendo todos os dados da etiqueta
     * @throws IllegalArgumentException se a entrega for nula
     */
    public String gerarEtiqueta(Entrega entrega) {
        validarEntrega(entrega);

        double valorFrete = calculadora.calcular(entrega);
        String dataHoraAtual = obterDataHoraAtual();

        return montarEtiqueta(entrega, valorFrete, dataHoraAtual);
    }

    /**
     * Gera um resumo simplificado do pedido.
     * 
     * @param entrega a entrega para a qual o resumo será gerado
     * @return string com resumo do pedido
     * @throws IllegalArgumentException se a entrega for nula
     */
    public String gerarResumoPedido(Entrega entrega) {
        validarEntrega(entrega);

        double valorFrete = calculadora.calcular(entrega);

        return String.format(
                "Pedido para %s com frete %s no valor de R$ %.2f",
                entrega.getDestinatario(),
                calculadora.getTipoFrete(),
                valorFrete);
    }

    /**
     * Calcula apenas o valor do frete sem gerar etiqueta.
     * 
     * @param entrega a entrega para a qual o frete será calculado
     * @return o valor do frete calculado
     * @throws IllegalArgumentException se a entrega for nula
     */
    public double calcularValorFrete(Entrega entrega) {
        validarEntrega(entrega);
        return calculadora.calcular(entrega);
    }

    private void validarEntrega(Entrega entrega) {
        if (entrega == null) {
            throw new IllegalArgumentException("A entrega não pode ser nula");
        }
    }

    private String obterDataHoraAtual() {
        return LocalDateTime.now().format(formatadorData);
    }

    private String montarEtiqueta(Entrega entrega, double valorFrete, String dataHora) {
        StringBuilder etiqueta = new StringBuilder();
        etiqueta.append("═══════════════════════════════════════\n");
        etiqueta.append("         ETIQUETA DE ENTREGA\n");
        etiqueta.append("═══════════════════════════════════════\n");
        etiqueta.append(String.format("Destinatário: %s\n", entrega.getDestinatario()));
        etiqueta.append(String.format("Endereço: %s\n", entrega.getEndereco()));
        etiqueta.append(String.format("Peso: %.2f kg\n", entrega.getPesoEmKg()));
        etiqueta.append("───────────────────────────────────────\n");
        etiqueta.append(String.format("Tipo de Frete: %s\n", calculadora.getTipoFrete()));
        etiqueta.append(String.format("Valor do Frete: R$ %.2f\n", valorFrete));
        etiqueta.append(String.format("Data/Hora: %s\n", dataHora));
        etiqueta.append("═══════════════════════════════════════\n");

        return etiqueta.toString();
    }
}