package estruturas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação de Pilha (Stack) genérica usando lista ligada internamente.
 *
 * MOTIVO DE USO: O histórico de chamados funciona como uma pilha — o último
 * chamado resolvido é o primeiro a ser consultado (LIFO). Isso simula um
 * registro de atividades recentes, igual ao histórico de um navegador.
 *
 * Operações principais em O(1): push, pop, peek.
 *
 * @param <T> Tipo do elemento armazenado na pilha.
 */
public class Pilha<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final int TAMANHO_MAXIMO = 100;

    private No<T> topo;
    private int tamanho;

    public Pilha() {
        this.topo = null;
        this.tamanho = 0;
    }

    /**
     * Empilha um elemento no topo — O(1).
     * Se atingir o tamanho máximo, remove o elemento mais antigo (fundo).
     */
    public void push(T dado) {
        No<T> novoNo = new No<>(dado);
        novoNo.proximo = topo;
        topo = novoNo;
        tamanho++;

        // Controle de tamanho máximo: remove o mais antigo se necessário
        if (tamanho > TAMANHO_MAXIMO) {
            removerMaisAntigo();
        }
    }

    /**
     * Remove e retorna o elemento do topo — O(1).
     * @throws RuntimeException se a pilha estiver vazia.
     */
    public T pop() {
        if (isEmpty()) throw new RuntimeException("Pilha vazia — não é possível remover.");
        T dado = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return dado;
    }

    /**
     * Retorna o elemento do topo sem removê-lo — O(1).
     * @throws RuntimeException se a pilha estiver vazia.
     */
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Pilha vazia.");
        return topo.dado;
    }

    /** Verifica se a pilha está vazia. */
    public boolean isEmpty() { return tamanho == 0; }

    /** Retorna o número de elementos na pilha. */
    public int size() { return tamanho; }

    /**
     * Retorna todos os elementos em ordem (topo primeiro) sem removê-los.
     */
    public List<T> getAll() {
        List<T> lista = new ArrayList<>();
        No<T> atual = topo;
        while (atual != null) {
            lista.add(atual.dado);
            atual = atual.proximo;
        }
        return lista;
    }

    /** Remove o elemento mais antigo (fundo da pilha) — O(n). */
    private void removerMaisAntigo() {
        if (topo == null) return;
        if (topo.proximo == null) {
            topo = null;
            tamanho = 0;
            return;
        }
        No<T> atual = topo;
        while (atual.proximo.proximo != null) {
            atual = atual.proximo;
        }
        atual.proximo = null;
        tamanho--;
    }

    /** Limpa todo o histórico da pilha. */
    public void limpar() {
        topo = null;
        tamanho = 0;
    }
}
