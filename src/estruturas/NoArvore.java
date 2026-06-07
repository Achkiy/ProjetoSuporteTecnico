package estruturas;

import java.io.Serializable;

/**
 * Nó da Árvore Binária de Busca.
 * Armazena um Chamado indexado pelo seu ID.
 */
public class NoArvore<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    int chave;       // chave de comparação (ID do chamado)
    T dado;          // dado armazenado
    NoArvore<T> esquerda;
    NoArvore<T> direita;

    public NoArvore(int chave, T dado) {
        this.chave = chave;
        this.dado = dado;
        this.esquerda = null;
        this.direita = null;
    }
}
