package servicos;

import estruturas.ListaLigada;
import modelo.Equipamento;
import modelo.TipoEquipamento;

import java.io.Serializable;
import java.util.List;

/**
 * Gerencia operações CRUD de equipamentos.
 * Usa ListaLigada internamente para armazenamento flexível.
 */
public class GerenciadorEquipamentos implements Serializable {
    private static final long serialVersionUID = 1L;

    private ListaLigada<Equipamento> equipamentos;
    private int proximoId;

    public GerenciadorEquipamentos() {
        this.equipamentos = new ListaLigada<>();
        this.proximoId = 1;
    }

    /** Cadastra um novo equipamento e retorna o objeto criado. */
    public Equipamento cadastrar(String nome, TipoEquipamento tipo, String localizacao, String patrimonio) {
        Equipamento e = new Equipamento(proximoId++, nome, tipo, localizacao, patrimonio);
        equipamentos.inserirNoFim(e);
        return e;
    }

    /** Busca equipamento por ID. Retorna null se não encontrar. */
    public Equipamento buscarPorId(int id) {
        return equipamentos.buscar(e -> e.getId() == id);
    }

    /** Busca equipamento por nome (parcial, case-insensitive). */
    public Equipamento buscarPorNome(String nome) {
        return equipamentos.buscar(e -> e.getNome().toLowerCase().contains(nome.toLowerCase()));
    }

    /** Remove equipamento por ID. Retorna true se removeu. */
    public boolean remover(int id) {
        return equipamentos.remover(e -> e.getId() == id);
    }

    /** Atualiza dados de um equipamento existente. */
    public boolean atualizar(int id, String nome, TipoEquipamento tipo, String localizacao, String patrimonio) {
        Equipamento existente = buscarPorId(id);
        if (existente == null) return false;
        existente.setNome(nome);
        existente.setTipo(tipo);
        existente.setLocalizacao(localizacao);
        existente.setPatrimonio(patrimonio);
        return true;
    }

    /** Lista todos os equipamentos cadastrados. */
    public List<Equipamento> listarTodos() {
        return equipamentos.listarTodos();
    }

    /** Retorna o total de equipamentos. */
    public int total() { return equipamentos.size(); }
}
