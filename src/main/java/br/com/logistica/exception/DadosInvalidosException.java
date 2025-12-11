package br.com.logistica.exception;

/**
 * Exceção lançada quando dados inválidos são fornecidos ao sistema.
 * 
 * <p>
 * Esta exceção é utilizada para validação de entrada de dados,
 * como destinatário vazio, peso negativo, etc.
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class DadosInvalidosException extends RuntimeException {

    /**
     * Construtor com mensagem de erro.
     * 
     * @param mensagem a mensagem descritiva do erro
     */
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }

    /**
     * Construtor com mensagem de erro e causa raiz.
     * 
     * @param mensagem a mensagem descritiva do erro
     * @param causa    a exceção que causou este erro
     */
    public DadosInvalidosException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
