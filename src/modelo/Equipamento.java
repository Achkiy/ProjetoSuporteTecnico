package modelo;

import java.io.Serializable;

/**
 * Representa um equipamento de TI cadastrado no sistema.
 * Armazenado na Lista Ligada de equipamentos.
 */
public class Equipamento implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private TipoEquipamento tipo;
    private String localizacao;
    private String patrimonio;

    public Equipamento(int id, String nome, TipoEquipamento tipo, String localizacao, String patrimonio) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.localizacao = localizacao;
        this.patrimonio = patrimonio;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public TipoEquipamento getTipo() { return tipo; }
    public String getLocalizacao() { return localizacao; }
    public String getPatrimonio() { return patrimonio; }

    public void setNome(String nome) { this.nome = nome; }
    public void setTipo(TipoEquipamento tipo) { this.tipo = tipo; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public void setPatrimonio(String patrimonio) { this.patrimonio = patrimonio; }

    @Override
    public String toString() {
        return String.format("[ID:%d] %s | %s | Local: %s | Pat.: %s",
                id, nome, tipo, localizacao, patrimonio);
    }
}
