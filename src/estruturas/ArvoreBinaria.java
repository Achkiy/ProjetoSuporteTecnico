package estruturas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação de Árvore Binária de Busca (BST) para indexar chamados por ID.
 *
 * MOTIVO DE USO: A busca por ID em uma lista simples é O(n). Em uma BST
 * balanceada, a busca é O(log n) — significativamente mais eficiente para
 * grandes volumes de chamados. A árvore mantém os IDs ordenados, permitindo
 * também percursos ordenados (inorder).
 *
 * Inserção, busca e remoção: O(log n) no caso médio, O(n) no pior caso.
 *
 * @param <T> Tipo do dado armazenado (Chamado).
 */
public class ArvoreBinaria<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private NoArvore<T> raiz;
    private int tamanho;

    public ArvoreBinaria() {
        this.raiz = null;
        this.tamanho = 0;
    }

    /**
     * Insere um elemento na árvore com a chave fornecida — O(log n).
     */
    public void inserir(int chave, T dado) {
        raiz = inserirRec(raiz, chave, dado);
        tamanho++;
    }

    private NoArvore<T> inserirRec(NoArvore<T> no, int chave, T dado) {
        if (no == null) return new NoArvore<>(chave, dado);
        if (chave < no.chave) no.esquerda = inserirRec(no.esquerda, chave, dado);
        else if (chave > no.chave) no.direita = inserirRec(no.direita, chave, dado);
        else no.dado = dado; // atualiza se chave já existe
        return no;
    }

    /**
     * Busca um elemento pela chave — O(log n).
     * @return Elemento encontrado ou null.
     */
    public T buscar(int chave) {
        NoArvore<T> resultado = buscarRec(raiz, chave);
        return resultado != null ? resultado.dado : null;
    }

    private NoArvore<T> buscarRec(NoArvore<T> no, int chave) {
        if (no == null || no.chave == chave) return no;
        if (chave < no.chave) return buscarRec(no.esquerda, chave);
        return buscarRec(no.direita, chave);
    }

    /**
     * Remove um elemento pela chave — O(log n).
     * @return true se removeu, false se não encontrou.
     */
    public boolean remover(int chave) {
        int tamanhoAntes = tamanho;
        raiz = removerRec(raiz, chave);
        if (tamanho < tamanhoAntes) return false; // não mudou
        // Corrige: o removerRec não decrementa, fazemos aqui
        return true;
    }

    private NoArvore<T> removerRec(NoArvore<T> no, int chave) {
        if (no == null) return null;

        if (chave < no.chave) {
            no.esquerda = removerRec(no.esquerda, chave);
        } else if (chave > no.chave) {
            no.direita = removerRec(no.direita, chave);
        } else {
            // Nó encontrado
            tamanho--;
            if (no.esquerda == null) return no.direita;
            if (no.direita == null) return no.esquerda;

            // Nó com dois filhos: substitui pelo menor da subárvore direita
            NoArvore<T> menor = encontrarMenor(no.direita);
            no.chave = menor.chave;
            no.dado = menor.dado;
            no.direita = removerRec(no.direita, menor.chave);
        }
        return no;
    }

    private NoArvore<T> encontrarMenor(NoArvore<T> no) {
        while (no.esquerda != null) no = no.esquerda;
        return no;
    }

    /**
     * Percurso Inorder (esquerda → raiz → direita) — retorna elementos em ordem crescente de chave.
     */
    public List<T> inorder() {
        List<T> lista = new ArrayList<>();
        inorderRec(raiz, lista);
        return lista;
    }

    private void inorderRec(NoArvore<T> no, List<T> lista) {
        if (no == null) return;
        inorderRec(no.esquerda, lista);
        lista.add(no.dado);
        inorderRec(no.direita, lista);
    }

    /**
     * Percurso Preorder (raiz → esquerda → direita).
     */
    public List<T> preorder() {
        List<T> lista = new ArrayList<>();
        preorderRec(raiz, lista);
        return lista;
    }

    private void preorderRec(NoArvore<T> no, List<T> lista) {
        if (no == null) return;
        lista.add(no.dado);
        preorderRec(no.esquerda, lista);
        preorderRec(no.direita, lista);
    }

    /**
     * Percurso Postorder (esquerda → direita → raiz).
     */
    public List<T> postorder() {
        List<T> lista = new ArrayList<>();
        postorderRec(raiz, lista);
        return lista;
    }

    private void postorderRec(NoArvore<T> no, List<T> lista) {
        if (no == null) return;
        postorderRec(no.esquerda, lista);
        postorderRec(no.direita, lista);
        lista.add(no.dado);
    }

    /**
     * Imprime a árvore de forma visual (rotacionada 90°, da direita para a esquerda).
     */
    public void printTree() {
        printTreeRec(raiz, "", true);
    }

    private void printTreeRec(NoArvore<T> no, String prefixo, boolean isUltimo) {
        if (no == null) return;
        System.out.println(prefixo + (isUltimo ? "└── " : "├── ") + no.chave);
        printTreeRec(no.esquerda, prefixo + (isUltimo ? "    " : "│   "), false);
        printTreeRec(no.direita, prefixo + (isUltimo ? "    " : "│   "), true);
    }

    /** Retorna o número de elementos na árvore. */
    public int size() { return tamanho; }

    /** Verifica se a árvore está vazia. */
    public boolean isEmpty() { return raiz == null; }
}
