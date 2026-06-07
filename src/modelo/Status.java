package modelo;

/**
 * Enum que representa os possíveis estados de um chamado técnico.
 */
public enum Status {
    AGUARDANDO("Aguardando Atendimento"),
    EM_ATENDIMENTO("Em Atendimento"),
    RESOLVIDO("Resolvido"),
    CANCELADO("Cancelado");

    private final String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }

    @Override
    public String toString() { return descricao; }
}
