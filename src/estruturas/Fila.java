package estruturas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação de Fila Circular (Circular Queue / Ring Buffer).
 *
 * MOTIVO DE USO: Chamados aguardando atendimento seguem o modelo FIFO —
 * o primeiro a chegar deve ser o primeiro a ser atendido.
 *
 * A implementação usa um vetor circular com ponteiros head e tail.
 * Ao invés de deslocar elementos na memória a cada remoção, os ponteiros
 * avançam ciclicamente usando o operador módulo (%), tornando enqueue e
 * dequeue O(1) sem nenhuma movimentação de dados.
 *
 * Quando a capacidade é atingida, o buffer expande automaticamente
 * para o dobro do tamanho, copiando os elementos na ordem FIFO correta.
 *
 * @param <T> Tipo do elemento armazenado na fila.
 */
public class Fila<T> implements Serializable {
    private static final long serialVersionUID = 2L;

    private static final int CAPACIDADE_INICIAL = 16;

    private Object[] elementos;
    private int head;       // índice do próximo elemento a ser removido
    private int tail;       // índice do próximo slot para inserção
    private int tamanho;
    private int capacidade;

    public Fila() {
        this.capacidade = CAPACIDADE_INICIAL;
        this.elementos = new Object[capacidade];
        this.head = 0;
        this.tail = 0;
        this.tamanho = 0;
    }

    /**
     * Adiciona um elemento no final da fila — O(1) amortizado.
     * Se a fila estiver cheia, expande automaticamente a capacidade.
     */
    public void enqueue(T dado) {
        if (tamanho == capacidade) {
            expandirCapacidade();
        }
        elementos[tail] = dado;
        tail = (tail + 1) % capacidade;
        tamanho++;
    }

    /**
     * Remove e retorna o elemento do início da fila — O(1).
     * @throws RuntimeException se a fila estiver vazia.
     */
    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("Fila vazia — não é possível remover.");
        @SuppressWarnings("unchecked")
        T dado = (T) elementos[head];
        elementos[head] = null;             // libera referência para o GC
        head = (head + 1) % capacidade;
        tamanho--;
        return dado;
    }

    /**
     * Retorna o elemento do início sem removê-lo — O(1).
     * @throws RuntimeException se a fila estiver vazia.
     */
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Fila vazia.");
        @SuppressWarnings("unchecked")
        T dado = (T) elementos[head];
        return dado;
    }

    /** Verifica se a fila está vazia. */
    public boolean isEmpty() { return tamanho == 0; }

    /** Verifica se a fila está cheia. */
    public boolean isFull() { return tamanho == capacidade; }

    /** Retorna o número de elementos na fila. */
    public int size() { return tamanho; }

    /** Retorna a capacidade atual do buffer. */
    public int capacidade() { return capacidade; }

    /**
     * Retorna todos os elementos em ordem FIFO (sem removê-los).
     * Percorre o buffer circular respeitando head e tail.
     */
    public List<T> getAll() {
        List<T> lista = new ArrayList<>(tamanho);
        for (int i = 0; i < tamanho; i++) {
            int indice = (head + i) % capacidade;
            @SuppressWarnings("unchecked")
            T dado = (T) elementos[indice];
            lista.add(dado);
        }
        return lista;
    }

    /**
     * Dobra a capacidade do buffer e reposiciona os elementos na ordem FIFO.
     * Chamado automaticamente quando a fila está cheia.
     */
    private void expandirCapacidade() {
        int novaCapacidade = capacidade * 2;
        Object[] novoBuffer = new Object[novaCapacidade];

        // Copia elementos na ordem lógica FIFO (head → tail)
        for (int i = 0; i < tamanho; i++) {
            novoBuffer[i] = elementos[(head + i) % capacidade];
        }

        elementos = novoBuffer;
        head = 0;
        tail = tamanho;
        capacidade = novaCapacidade;
    }
}
