package principal;

import persistencia.Persistencia;
import persistencia.Persistencia.EstadoSistema;
import servicos.GerenciadorChamados;
import servicos.GerenciadorEquipamentos;
import servicos.GerenciadorUsuarios;
import ui.Menu;

/**
 * Ponto de entrada do Sistema de Suporte Técnico de Informática.
 *
 * Estruturas de dados utilizadas:
 *   - Fila (Queue)        → chamados aguardando atendimento (FIFO)
 *   - Pilha (Stack)       → histórico de chamados concluídos (LIFO)
 *   - Lista Ligada        → armazenamento de usuários e equipamentos
 *   - Árvore Binária BST  → índice de chamados para busca por ID em O(log n)
 */
public class SistemaSuporteTecnico {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE SUPORTE TÉCNICO DE TI       ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // Tenta carregar dados persistidos de execuções anteriores
        GerenciadorUsuarios gerUsuarios;
        GerenciadorEquipamentos gerEquipamentos;
        GerenciadorChamados gerChamados;

        EstadoSistema estado = Persistencia.carregar();
        if (estado != null) {
            gerUsuarios = estado.usuarios;
            gerEquipamentos = estado.equipamentos;
            gerChamados = estado.chamados;
        } else {
            System.out.println("Nenhum dado encontrado — iniciando novo banco de dados.");
            gerUsuarios = new GerenciadorUsuarios();
            gerEquipamentos = new GerenciadorEquipamentos();
            gerChamados = new GerenciadorChamados();
        }

        Menu menu = new Menu(gerUsuarios, gerEquipamentos, gerChamados);
        menu.iniciar();
    }
}
