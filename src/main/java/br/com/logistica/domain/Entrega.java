package br.com.logistica.domain;

import br.com.logistica.exception.DadosInvalidosException;

/**
 * Classe imutável que representa uma entrega no sistema de logística.
 * 
 * <p>
 * Esta classe encapsula todas as informações necessárias para processar uma
 * entrega,
 * incluindo dados do destinatário, endereço, peso e tipo de frete.
 * </p>
 * 
 * <p>
 * A imutabilidade garante thread-safety e previne modificações acidentais dos
 * dados.
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public final class Entrega {

    private final String destinatario;
    private final String endereco;
    private final double pesoEmKg;
    private final String tipoFrete; // Novo campo

    /**
     * Construtor completo para criar uma nova entrega.
     * 
     * @param destinatario o nome do destinatário (não pode ser nulo ou vazio)
     * @param endereco     o endereço de entrega (não pode ser nulo ou vazio)
     * @param pesoEmKg     o peso da entrega em quilogramas (deve ser maior que 0 e
     *                     menor ou igual a 1000)
     * @param tipoFrete    o tipo de frete desejado (não pode ser nulo ou vazio)
     * @throws DadosInvalidosException se algum parâmetro for inválido
     */
    public Entrega(String destinatario, String endereco, double pesoEmKg, String tipoFrete) {
        validarDestinatario(destinatario);
        validarEndereco(endereco);
        validarPeso(pesoEmKg);
        validarTipoFrete(tipoFrete);

        this.destinatario = destinatario;
        this.endereco = endereco;
        this.pesoEmKg = pesoEmKg;
        this.tipoFrete = tipoFrete;
    }

    /**
     * Construtor legado para compatibilidade com código existente.
     * Cria uma entrega com tipo de frete padrão.
     * 
     * @param destinatario o nome do destinatário (não pode ser nulo ou vazio)
     * @param endereco     o endereço de entrega (não pode ser nulo ou vazio)
     * @param pesoEmKg     o peso da entrega em quilogramas (deve ser maior que 0 e
     *                     menor ou igual a 1000)
     * @throws DadosInvalidosException se algum parâmetro for inválido
     */
    public Entrega(String destinatario, String endereco, double pesoEmKg) {
        this(destinatario, endereco, pesoEmKg, "PADRAO");
    }

    private void validarDestinatario(String destinatario) {
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new DadosInvalidosException("O destinatário não pode ser nulo ou vazio");
        }
    }

    private void validarEndereco(String endereco) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new DadosInvalidosException("O endereço não pode ser nulo ou vazio");
        }
    }

    private void validarTipoFrete(String tipoFrete) {
        if (tipoFrete == null || tipoFrete.trim().isEmpty()) {
            throw new DadosInvalidosException("O tipo de frete é obrigatório");
        }
    }

    private void validarPeso(double peso) {
        if (peso <= 0) {
            throw new DadosInvalidosException("O peso deve ser maior que zero");
        }
        if (peso > 1000) {
            throw new DadosInvalidosException("O peso não pode exceder 1000kg");
        }
    }

    /**
     * Retorna o nome do destinatário.
     * 
     * @return o nome do destinatário
     */
    public String getDestinatario() {
        return destinatario;
    }

    /**
     * Retorna o endereço de entrega.
     * 
     * @return o endereço de entrega
     */
    public String getEndereco() {
        return endereco;
    }

    /**
     * Retorna o peso da entrega em quilogramas.
     * 
     * @return o peso em kg
     */
    public double getPesoEmKg() {
        return pesoEmKg;
    }

    /**
     * Retorna o tipo de frete selecionado.
     * 
     * @return o identificador do tipo de frete
     */
    public String getTipoFrete() {
        return tipoFrete;
    }

    /**
     * Cria uma nova instância de Entrega com peso ajustado.
     * Mantém todos os outros dados inalterados.
     * 
     * @param novoPeso o novo peso em quilogramas
     * @return uma nova instância de Entrega com o peso modificado
     * @throws DadosInvalidosException se o novo peso for inválido
     */
    public Entrega comPesoAjustado(double novoPeso) {
        return new Entrega(this.destinatario, this.endereco, novoPeso, this.tipoFrete);
    }

    @Override
    public String toString() {
        return String.format("Entrega[destinatario=%s, endereco=%s, peso=%.2fkg, tipo=%s]",
                destinatario, endereco, pesoEmKg, tipoFrete);
    }
}