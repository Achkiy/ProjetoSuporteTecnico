package modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um chamado técnico no sistema.
 * É a entidade central do sistema — transita pela Fila Circular (aguardando),
 * é indexada na Árvore Binária (busca por ID) e arquivada na Pilha (histórico).
 *
 * O atendimento é estritamente FIFO — sem prioridade entre chamados.
 */
public class Chamado implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private int id;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private Usuario solicitante;
    private Equipamento equipamento;
    private String descricao;
    private Status status;
    private String tecnicoResponsavel;
    private List<String> observacoes;

    public Chamado(int id, Usuario solicitante, Equipamento equipamento, String descricao) {
        this.id = id;
        this.solicitante = solicitante;
        this.equipamento = equipamento;
        this.descricao = descricao;
        this.status = Status.AGUARDANDO;
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
        this.observacoes = new ArrayList<>();
        this.tecnicoResponsavel = "Não atribuído";
    }

    // Getters
    public int getId() { return id; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public Usuario getSolicitante() { return solicitante; }
    public Equipamento getEquipamento() { return equipamento; }
    public String getDescricao() { return descricao; }
    public Status getStatus() { return status; }
    public String getTecnicoResponsavel() { return tecnicoResponsavel; }
    public List<String> getObservacoes() { return observacoes; }

    // Setters
    public void setStatus(Status status) {
        this.status = status;
        this.dataAtualizacao = LocalDateTime.now();
    }
    public void setTecnicoResponsavel(String tecnico) { this.tecnicoResponsavel = tecnico; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public void adicionarObservacao(String obs) {
        String registro = "[" + LocalDateTime.now().format(FMT) + "] " + obs;
        this.observacoes.add(registro);
        this.dataAtualizacao = LocalDateTime.now();
    }

    /**
     * Retorna uma linha resumida do chamado para exibição em listagens.
     */
    public String resumo() {
        return String.format("#%04d | %-18s | %s | %s",
                id,
                status.getDescricao(),
                dataCriacao.format(FMT),
                solicitante.getNome());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════╗\n");
        sb.append(String.format("║ CHAMADO #%04d                                ║\n", id));
        sb.append("╠══════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Status    : %-33s║\n", status.getDescricao()));
        sb.append(String.format("║ Criado em : %-33s║\n", dataCriacao.format(FMT)));
        sb.append(String.format("║ Atualizado: %-33s║\n", dataAtualizacao.format(FMT)));
        sb.append(String.format("║ Solicitante: %-32s║\n", solicitante.getNome()));
        sb.append(String.format("║ Depto     : %-33s║\n", solicitante.getDepartamento()));
        sb.append(String.format("║ Equipamento: %-32s║\n", equipamento.getNome()));
        sb.append(String.format("║ Técnico   : %-33s║\n", tecnicoResponsavel));
        sb.append("╠══════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Descrição : %-33s║\n", truncar(descricao, 33)));
        if (descricao.length() > 33) {
            String resto = descricao.substring(33);
            while (!resto.isEmpty()) {
                String parte = resto.length() > 44 ? resto.substring(0, 44) : resto;
                sb.append(String.format("║             %-33s║\n", truncar(parte, 33)));
                resto = parte.length() < resto.length() ? resto.substring(parte.length()) : "";
            }
        }
        if (!observacoes.isEmpty()) {
            sb.append("╠══════════════════════════════════════════════╣\n");
            sb.append("║ Observações:                                 ║\n");
            for (String obs : observacoes) {
                sb.append(String.format("║  • %-43s║\n", truncar(obs, 43)));
            }
        }
        sb.append("╚══════════════════════════════════════════════╝");
        return sb.toString();
    }

    private String truncar(String s, int max) {
        if (s == null) return "";
        return s.length() <= max ? s : s.substring(0, max - 3) + "...";
    }
}
