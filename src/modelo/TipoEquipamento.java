package modelo;

/**
 * Enum que representa os tipos de equipamento suportados pelo sistema.
 */
public enum TipoEquipamento {
    COMPUTADOR("Computador"),
    NOTEBOOK("Notebook"),
    IMPRESSORA("Impressora"),
    MONITOR("Monitor"),
    SERVIDOR("Servidor"),
    ROTEADOR("Roteador"),
    SWITCH("Switch"),
    OUTRO("Outro");

    private final String descricao;

    TipoEquipamento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }

    @Override
    public String toString() { return descricao; }

    public static TipoEquipamento fromInt(int opcao) {
        TipoEquipamento[] valores = values();
        if (opcao < 1 || opcao > valores.length)
            throw new IllegalArgumentException("Tipo inválido: " + opcao);
        return valores[opcao - 1];
    }
}
