package modelo;

import java.io.Serializable;

/**
 * Representa um usuário (solicitante de suporte) no sistema.
 * Armazenado na Lista Ligada de usuários.
 */
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private String email;
    private String departamento;
    private String telefone;

    public Usuario(int id, String nome, String email, String departamento, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.departamento = departamento;
        this.telefone = telefone;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getDepartamento() { return departamento; }
    public String getTelefone() { return telefone; }

    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString() {
        return String.format("[ID:%d] %s | %s | %s | %s", id, nome, email, departamento, telefone);
    }
}
