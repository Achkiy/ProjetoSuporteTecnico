package estruturas;

import java.io.Serializable;

/**
 * Nó genérico utilizado pela Lista Ligada e pela Fila.
 * Contém o dado armazenado e uma referência ao próximo nó.
 */
public class No<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    T dado;
    No<T> proximo;

    public No(T dado) {
        this.dado = dado;
        this.proximo = null;
    }
}
