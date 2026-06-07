package estruturas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Implementação de Lista Duplamente Ligada (Doubly Linked List) genérica.
 *
 * MOTIVO DE USO: Usuários e equipamentos precisam de inserção e remoção
 * eficientes em qualquer posição, sem realocação de memória (diferente de
 * ArrayList). A lista duplamente ligada permite navegação em ambas as
 * direções, facilitando remoção sem percorrer do início.
 *
 * Inserção/remoção no início/fim: O(1).
 * Busca e remoção por valor: O(n).
 *
 * @param <T> Tipo do elemento armazenado.
 */
public class ListaLigada<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Nó interno com referências para o anterior e próximo. */
    private static class NoDuplo<T> implements Serializable {
        private static final long serialVersionUID = 1L;
        T dado;
        NoDuplo<T> proximo;
        NoDuplo<T> anterior;

        NoDuplo(T dado) {
            this.dado = dado;
        }
    }

    private NoDuplo<T> cabeca;
    private NoDuplo<T> cauda;
    private int tamanho;

    public ListaLigada() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    /** Insere elemento no fim da lista — O(1). */
    public void inserirNoFim(T dado) {
        NoDuplo<T> novoNo = new NoDuplo<>(dado);
        if (isEmpty()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.anterior = cauda;
            cauda.proximo = novoNo;
            cauda = novoNo;
        }
        tamanho++;
    }

    /** Insere elemento no início da lista — O(1). */
    public void inserirNoInicio(T dado) {
        NoDuplo<T> novoNo = new NoDuplo<>(dado);
        if (isEmpty()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.proximo = cabeca;
            cabeca.anterior = novoNo;
            cabeca = novoNo;
        }
        tamanho++;
    }

    /**
     * Busca o primeiro elemento que satisfaz o predicado — O(n).
     * @param predicado Condição de busca (ex: u -> u.getId() == id)
     * @return Elemento encontrado ou null.
     */
    public T buscar(Predicate<T> predicado) {
        NoDuplo<T> atual = cabeca;
        while (atual != null) {
            if (predicado.test(atual.dado)) return atual.dado;
            atual = atual.proximo;
        }
        return null;
    }

    /**
     * Remove o primeiro elemento que satisfaz o predicado — O(n).
     * @return true se removeu, false se não encontrou.
     */
    public boolean remover(Predicate<T> predicado) {
        NoDuplo<T> atual = cabeca;
        while (atual != null) {
            if (predicado.test(atual.dado)) {
                if (atual.anterior != null) atual.anterior.proximo = atual.proximo;
                else cabeca = atual.proximo;

                if (atual.proximo != null) atual.proximo.anterior = atual.anterior;
                else cauda = atual.anterior;

                tamanho--;
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    /**
     * Atualiza o primeiro elemento que satisfaz o predicado — O(n).
     * @return true se atualizou, false se não encontrou.
     */
    public boolean atualizar(Predicate<T> predicado, T novoDado) {
        NoDuplo<T> atual = cabeca;
        while (atual != null) {
            if (predicado.test(atual.dado)) {
                atual.dado = novoDado;
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    /** Retorna todos os elementos em uma List — O(n). */
    public List<T> listarTodos() {
        List<T> lista = new ArrayList<>();
        NoDuplo<T> atual = cabeca;
        while (atual != null) {
            lista.add(atual.dado);
            atual = atual.proximo;
        }
        return lista;
    }

    /** Verifica se a lista está vazia. */
    public boolean isEmpty() { return tamanho == 0; }

    /** Retorna o número de elementos. */
    public int size() { return tamanho; }
}
