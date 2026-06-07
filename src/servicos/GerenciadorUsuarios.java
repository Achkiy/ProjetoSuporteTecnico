package servicos;

import estruturas.ListaLigada;
import modelo.Usuario;

import java.io.Serializable;
import java.util.List;

/**
 * Gerencia operações CRUD de usuários.
 * Usa ListaLigada internamente para armazenamento flexível.
 */
public class GerenciadorUsuarios implements Serializable {
    private static final long serialVersionUID = 1L;

    private ListaLigada<Usuario> usuarios;
    private int proximoId;

    public GerenciadorUsuarios() {
        this.usuarios = new ListaLigada<>();
        this.proximoId = 1;
    }

    /** Cadastra um novo usuário e retorna o objeto criado. */
    public Usuario cadastrar(String nome, String email, String departamento, String telefone) {
        Usuario u = new Usuario(proximoId++, nome, email, departamento, telefone);
        usuarios.inserirNoFim(u);
        return u;
    }

    /** Busca usuário por ID. Retorna null se não encontrar. */
    public Usuario buscarPorId(int id) {
        return usuarios.buscar(u -> u.getId() == id);
    }

    /** Busca usuário por nome (parcial, case-insensitive). */
    public Usuario buscarPorNome(String nome) {
        return usuarios.buscar(u -> u.getNome().toLowerCase().contains(nome.toLowerCase()));
    }

    /** Remove usuário por ID. Retorna true se removeu. */
    public boolean remover(int id) {
        return usuarios.remover(u -> u.getId() == id);
    }

    /** Atualiza dados de um usuário existente. */
    public boolean atualizar(int id, String nome, String email, String departamento, String telefone) {
        Usuario existente = buscarPorId(id);
        if (existente == null) return false;
        existente.setNome(nome);
        existente.setEmail(email);
        existente.setDepartamento(departamento);
        existente.setTelefone(telefone);
        return true;
    }

    /** Lista todos os usuários cadastrados. */
    public List<Usuario> listarTodos() {
        return usuarios.listarTodos();
    }

    /** Retorna o total de usuários. */
    public int total() { return usuarios.size(); }
}
