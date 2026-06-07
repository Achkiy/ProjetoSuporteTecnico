package persistencia;

import servicos.GerenciadorChamados;
import servicos.GerenciadorEquipamentos;
import servicos.GerenciadorUsuarios;

import java.io.*;

/**
 * Responsável por salvar e carregar o estado do sistema em arquivo binário.
 * Usa serialização Java para persistir todos os dados entre execuções.
 */
public class Persistencia {

    private static final String ARQUIVO = "dados/sistema.dat";

    /** Container que agrupa todos os gerenciadores para serialização. */
    public static class EstadoSistema implements Serializable {
        private static final long serialVersionUID = 1L;
        public GerenciadorUsuarios usuarios;
        public GerenciadorEquipamentos equipamentos;
        public GerenciadorChamados chamados;

        public EstadoSistema(GerenciadorUsuarios u, GerenciadorEquipamentos e, GerenciadorChamados c) {
            this.usuarios = u;
            this.equipamentos = e;
            this.chamados = c;
        }
    }

    /**
     * Salva o estado completo do sistema no arquivo de dados.
     */
    public static void salvar(GerenciadorUsuarios usuarios,
                               GerenciadorEquipamentos equipamentos,
                               GerenciadorChamados chamados) {
        new File("dados").mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(new EstadoSistema(usuarios, equipamentos, chamados));
            System.out.println("✔ Dados salvos com sucesso.");
        } catch (IOException e) {
            System.out.println("✘ Erro ao salvar dados: " + e.getMessage());
        }
    }

    /**
     * Carrega o estado do sistema a partir do arquivo de dados.
     * @return EstadoSistema carregado, ou null se não existir arquivo.
     */
    public static EstadoSistema carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            EstadoSistema estado = (EstadoSistema) ois.readObject();
            System.out.println("✔ Dados carregados com sucesso.");
            return estado;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("✘ Erro ao carregar dados: " + e.getMessage());
            return null;
        }
    }
}
