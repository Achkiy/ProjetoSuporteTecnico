package servicos;

import estruturas.ArvoreBinaria;
import estruturas.Fila;
import estruturas.Pilha;
import modelo.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Gerencia o ciclo de vida completo dos chamados técnicos.
 *
 * Estruturas utilizadas:
 * - Fila Circular: chamados aguardando atendimento (FIFO estrito, sem prioridade)
 * - Pilha: histórico de chamados concluídos (LIFO)
 * - ArvoreBinaria: índice de todos os chamados por ID para busca O(log n)
 */
public class GerenciadorChamados implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Fila Circular FIFO: chamados aguardando atendimento. */
    private Fila<Chamado> filaEspera;

    /** Pilha LIFO: histórico de chamados resolvidos/cancelados. */
    private Pilha<Chamado> historico;

    /**
     * Árvore Binária de Busca: índice de TODOS os chamados (qualquer status)
     * para busca eficiente por ID em O(log n).
     */
    private ArvoreBinaria<Chamado> indicePorId;

    /** Chamados atualmente em atendimento (fora da fila, não no histórico). */
    private List<Chamado> emAtendimento;

    private int proximoId;

    public GerenciadorChamados() {
        this.filaEspera = new Fila<>();
        this.historico = new Pilha<>();
        this.indicePorId = new ArvoreBinaria<>();
        this.emAtendimento = new ArrayList<>();
        this.proximoId = 1;
    }

    /**
     * Cria um novo chamado e o enfileira para atendimento.
     * O atendimento é estritamente FIFO — sem prioridade.
     */
    public Chamado criarChamado(Usuario solicitante, Equipamento equipamento, String descricao) {
        Chamado chamado = new Chamado(proximoId++, solicitante, equipamento, descricao);
        filaEspera.enqueue(chamado);
        indicePorId.inserir(chamado.getId(), chamado);
        return chamado;
    }

    /**
     * Atende o próximo chamado da fila (FIFO).
     * Move da Fila Circular para "Em Atendimento".
     * @param tecnico Nome do técnico responsável.
     * @return Chamado que entrou em atendimento, ou null se a fila está vazia.
     */
    public Chamado atenderProximo(String tecnico) {
        if (filaEspera.isEmpty()) return null;
        Chamado chamado = filaEspera.dequeue();
        chamado.setStatus(Status.EM_ATENDIMENTO);
        chamado.setTecnicoResponsavel(tecnico);
        chamado.adicionarObservacao("Atendimento iniciado por: " + tecnico);
        emAtendimento.add(chamado);
        return chamado;
    }

    /**
     * Conclui um chamado em atendimento, movendo-o para o histórico (Pilha).
     * @param idChamado ID do chamado a concluir.
     * @param observacao Observação final do técnico.
     * @param cancelado true para cancelar, false para resolver.
     * @return true se concluído com sucesso.
     */
    public boolean concluirChamado(int idChamado, String observacao, boolean cancelado) {
        Chamado chamado = null;
        for (Chamado c : emAtendimento) {
            if (c.getId() == idChamado) { chamado = c; break; }
        }
        if (chamado == null) return false;

        emAtendimento.remove(chamado);
        chamado.setStatus(cancelado ? Status.CANCELADO : Status.RESOLVIDO);
        chamado.adicionarObservacao((cancelado ? "Cancelado: " : "Resolvido: ") + observacao);
        historico.push(chamado);
        return true;
    }

    /**
     * Adiciona observação a um chamado em atendimento.
     */
    public boolean adicionarObservacao(int idChamado, String observacao) {
        for (Chamado c : emAtendimento) {
            if (c.getId() == idChamado) {
                c.adicionarObservacao(observacao);
                return true;
            }
        }
        return false;
    }

    /**
     * Busca chamado por ID usando a Árvore Binária — O(log n).
     */
    public Chamado buscarPorId(int id) {
        return indicePorId.buscar(id);
    }

    /**
     * Lista todos os chamados em ordem crescente de ID (inorder da BST).
     */
    public List<Chamado> listarTodosOrdenados() {
        return indicePorId.inorder();
    }

    /**
     * Filtra chamados por status.
     */
    public List<Chamado> filtrarPorStatus(Status status) {
        return listarTodosOrdenados().stream()
                .filter(c -> c.getStatus() == status)
                .collect(Collectors.toList());
    }

    // Getters das estruturas
    public Fila<Chamado> getFilaEspera() { return filaEspera; }
    public Pilha<Chamado> getHistorico() { return historico; }
    public ArvoreBinaria<Chamado> getIndicePorId() { return indicePorId; }
    public List<Chamado> getEmAtendimento() { return emAtendimento; }

    public int totalChamados() { return indicePorId.size(); }
    public int totalNaFila() { return filaEspera.size(); }
    public int totalEmAtendimento() { return emAtendimento.size(); }
    public int totalNoHistorico() { return historico.size(); }

    /** Relatório resumido de chamados por status. */
    public String relatorio() {
        List<Chamado> todos = listarTodosOrdenados();
        long aguardando = todos.stream().filter(c -> c.getStatus() == Status.AGUARDANDO).count();
        long emAt = todos.stream().filter(c -> c.getStatus() == Status.EM_ATENDIMENTO).count();
        long resolvidos = todos.stream().filter(c -> c.getStatus() == Status.RESOLVIDO).count();
        long cancelados = todos.stream().filter(c -> c.getStatus() == Status.CANCELADO).count();

        return String.format(
            "╔════════════════════════════════╗\n" +
            "║       RELATORIO DE CHAMADOS    ║\n" +
            "╠════════════════════════════════╣\n" +
            "║ Total geral     : %-12d║\n" +
            "║ Aguardando      : %-12d║\n" +
            "║ Em atendimento  : %-12d║\n" +
            "║ Resolvidos      : %-12d║\n" +
            "║ Cancelados      : %-12d║\n" +
            "╚════════════════════════════════╝",
            todos.size(), aguardando, emAt, resolvidos, cancelados
        );
    }
}
