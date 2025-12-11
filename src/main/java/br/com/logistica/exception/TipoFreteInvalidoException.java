package br.com.logistica.exception;

/**
 * Exceção lançada quando um tipo de frete inválido ou não suportado é
 * solicitado.
 * 
 * <p>
 * Esta exceção é utilizada pela factory quando um tipo de frete
 * não registrado é requisitado.
 * </p>
 * 
 * @author Sistema de Logística
 * @version 1.0.0
 * @since 1.0.0
 */
public class TipoFreteInvalidoException extends RuntimeException {

    /**
     * Construtor com mensagem de erro.
     * 
     * @param mensagem a mensagem descritiva do erro
     */
    public TipoFreteInvalidoException(String mensagem) {
        super(mensagem);
    }
}
