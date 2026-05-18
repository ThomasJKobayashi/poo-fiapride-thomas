package br.com.fiapride.interfaces;

/**
 * Interface Rastreavel - contrato para objetos que podem ser rastreados pelo GPS.
 * Qualquer classe que implementar esta interface DEVE fornecer sua localizacao.
 */
public interface Rastreavel {

    // Constante de interface
    String PROVEDOR_GPS = "FiapRide GPS v1.0";

    /**
     * Retorna a localizacao atual do objeto rastreavel.
     * @return String com a localizacao formatada
     */
    String obterLocalizacao();

    /**
     * Verifica se o objeto esta disponivel para rastreamento.
     * @return true se esta ativo e rastreavel
     */
    boolean estaAtivo();
}
