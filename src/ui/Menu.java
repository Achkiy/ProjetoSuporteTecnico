package ui;

import modelo.*;
import persistencia.Persistencia;
import servicos.GerenciadorChamados;
import servicos.GerenciadorEquipamentos;
import servicos.GerenciadorUsuarios;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Interface textual (console) do sistema.
 * Coordena todos os menus e interações com o usuário.
 */
public class Menu {

    private final Scanner scanner;
    private final GerenciadorUsuarios gerUsuarios;
    private final GerenciadorEquipamentos gerEquipamentos;
    private final GerenciadorChamados gerChamados;

    public Menu(GerenciadorUsuarios gerUsuarios,
                GerenciadorEquipamentos gerEquipamentos,
                GerenciadorChamados gerChamados) {
        this.scanner = new Scanner(System.in);
        this.gerUsuarios = gerUsuarios;
        this.gerEquipamentos = gerEquipamentos;
        this.gerChamados = gerChamados;
    }

    // ─────────────────────────────────────────────────────────────
    // MENU PRINCIPAL
    // ─────────────────────────────────────────────────────────────

    public void iniciar() {
        boolean rodando = true;
        while (rodando) {
            exibirMenuPrincipal();
            int opcao = lerInteiro("Escolha uma opcao: ");
            switch (opcao) {
                case 1: menuUsuarios(); break;
                case 2: menuEquipamentos(); break;
                case 3: menuChamados(); break;
                case 4: menuBusca(); break;
                case 5: menuHistorico(); break;
                case 6: menuRelatorio(); break;
                case 7: menuArvore(); break;
                case 0:
                    salvarAntesDeSair();
                    rodando = false;
                    break;
                default: erro("Opcao invalida.");
            }
        }
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n==========================================");
        System.out.println("     SISTEMA DE SUPORTE TECNICO - TI      ");
        System.out.println("==========================================");
        System.out.printf("  Fila: %-5d | Em Atend.: %-5d%n",
                gerChamados.totalNaFila(), gerChamados.totalEmAtendimento());
        System.out.println("------------------------------------------");
        System.out.println("  1. Gerenciar Usuarios");
        System.out.println("  2. Gerenciar Equipamentos");
        System.out.println("  3. Gerenciar Chamados");
        System.out.println("  4. Buscar Chamado");
        System.out.println("  5. Historico de Chamados (Pilha)");
        System.out.println("  6. Relatorio Geral");
        System.out.println("  7. Visualizar Arvore de IDs");
        System.out.println("  0. Salvar e Sair");
        System.out.println("==========================================");
    }

    // ─────────────────────────────────────────────────────────────
    // MENU USUÁRIOS
    // ─────────────────────────────────────────────────────────────

    private void menuUsuarios() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n== USUARIOS ==============================");
            System.out.println("  1. Cadastrar usuario");
            System.out.println("  2. Listar todos os usuarios");
            System.out.println("  3. Buscar usuario por ID");
            System.out.println("  4. Atualizar usuario");
            System.out.println("  5. Remover usuario");
            System.out.println("  0. Voltar");
            int opcao = lerInteiro("Opcao: ");
            switch (opcao) {
                case 1: cadastrarUsuario(); break;
                case 2: listarUsuarios(); break;
                case 3: buscarUsuarioPorId(); break;
                case 4: atualizarUsuario(); break;
                case 5: removerUsuario(); break;
                case 0: voltar = true; break;
                default: erro("Opcao invalida.");
            }
        }
    }

    private void cadastrarUsuario() {
        System.out.println("\n-- Cadastrar Usuario --");
        String nome = lerString("Nome: ");
        String email = lerString("Email: ");
        String depto = lerString("Departamento: ");
        String tel = lerString("Telefone: ");
        Usuario u = gerUsuarios.cadastrar(nome, email, depto, tel);
        sucesso("Usuario cadastrado: " + u);
    }

    private void listarUsuarios() {
        List<Usuario> lista = gerUsuarios.listarTodos();
        if (lista.isEmpty()) { info("Nenhum usuario cadastrado."); return; }
        System.out.println("\n-- Usuarios Cadastrados ------------------");
        lista.forEach(System.out::println);
    }

    private void buscarUsuarioPorId() {
        int id = lerInteiro("ID do usuario: ");
        Usuario u = gerUsuarios.buscarPorId(id);
        if (u == null) erro("Usuario nao encontrado.");
        else System.out.println(u);
    }

    private void atualizarUsuario() {
        int id = lerInteiro("ID do usuario a atualizar: ");
        Usuario existente = gerUsuarios.buscarPorId(id);
        if (existente == null) { erro("Usuario nao encontrado."); return; }
        System.out.println("Deixe em branco para manter o valor atual.");
        String nome = lerStringOpcional("Nome [" + existente.getNome() + "]: ", existente.getNome());
        String email = lerStringOpcional("Email [" + existente.getEmail() + "]: ", existente.getEmail());
        String depto = lerStringOpcional("Depto [" + existente.getDepartamento() + "]: ", existente.getDepartamento());
        String tel = lerStringOpcional("Tel [" + existente.getTelefone() + "]: ", existente.getTelefone());
        gerUsuarios.atualizar(id, nome, email, depto, tel);
        sucesso("Usuario atualizado.");
    }

    private void removerUsuario() {
        int id = lerInteiro("ID do usuario a remover: ");
        if (gerUsuarios.remover(id)) sucesso("Usuario removido.");
        else erro("Usuario nao encontrado.");
    }

    // ─────────────────────────────────────────────────────────────
    // MENU EQUIPAMENTOS
    // ─────────────────────────────────────────────────────────────

    private void menuEquipamentos() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n== EQUIPAMENTOS ==========================");
            System.out.println("  1. Cadastrar equipamento");
            System.out.println("  2. Listar todos os equipamentos");
            System.out.println("  3. Buscar equipamento por ID");
            System.out.println("  4. Atualizar equipamento");
            System.out.println("  5. Remover equipamento");
            System.out.println("  0. Voltar");
            int opcao = lerInteiro("Opcao: ");
            switch (opcao) {
                case 1: cadastrarEquipamento(); break;
                case 2: listarEquipamentos(); break;
                case 3: buscarEquipamentoPorId(); break;
                case 4: atualizarEquipamento(); break;
                case 5: removerEquipamento(); break;
                case 0: voltar = true; break;
                default: erro("Opcao invalida.");
            }
        }
    }

    private void cadastrarEquipamento() {
        System.out.println("\n-- Cadastrar Equipamento --");
        String nome = lerString("Nome/Descricao: ");
        TipoEquipamento tipo = lerTipoEquipamento();
        String local = lerString("Localizacao (ex: Sala 203): ");
        String pat = lerString("Numero de patrimonio: ");
        Equipamento e = gerEquipamentos.cadastrar(nome, tipo, local, pat);
        sucesso("Equipamento cadastrado: " + e);
    }

    private void listarEquipamentos() {
        List<Equipamento> lista = gerEquipamentos.listarTodos();
        if (lista.isEmpty()) { info("Nenhum equipamento cadastrado."); return; }
        System.out.println("\n-- Equipamentos Cadastrados --------------");
        lista.forEach(System.out::println);
    }

    private void buscarEquipamentoPorId() {
        int id = lerInteiro("ID do equipamento: ");
        Equipamento e = gerEquipamentos.buscarPorId(id);
        if (e == null) erro("Equipamento nao encontrado.");
        else System.out.println(e);
    }

    private void atualizarEquipamento() {
        int id = lerInteiro("ID do equipamento a atualizar: ");
        Equipamento ex = gerEquipamentos.buscarPorId(id);
        if (ex == null) { erro("Equipamento nao encontrado."); return; }
        System.out.println("Deixe em branco para manter o valor atual.");
        String nome = lerStringOpcional("Nome [" + ex.getNome() + "]: ", ex.getNome());
        TipoEquipamento tipo = lerTipoEquipamentoOpcional(ex.getTipo());
        String local = lerStringOpcional("Local [" + ex.getLocalizacao() + "]: ", ex.getLocalizacao());
        String pat = lerStringOpcional("Pat. [" + ex.getPatrimonio() + "]: ", ex.getPatrimonio());
        gerEquipamentos.atualizar(id, nome, tipo, local, pat);
        sucesso("Equipamento atualizado.");
    }

    private void removerEquipamento() {
        int id = lerInteiro("ID do equipamento a remover: ");
        if (gerEquipamentos.remover(id)) sucesso("Equipamento removido.");
        else erro("Equipamento nao encontrado.");
    }

    // ─────────────────────────────────────────────────────────────
    // MENU CHAMADOS
    // ─────────────────────────────────────────────────────────────

    private void menuChamados() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n== CHAMADOS ==============================");
            System.out.printf("  Fila: %d | Em atendimento: %d%n",
                    gerChamados.totalNaFila(), gerChamados.totalEmAtendimento());
            System.out.println("  1. Criar novo chamado");
            System.out.println("  2. Ver fila de espera");
            System.out.println("  3. Atender proximo da fila");
            System.out.println("  4. Ver chamados em atendimento");
            System.out.println("  5. Adicionar observacao a chamado");
            System.out.println("  6. Concluir/Cancelar chamado");
            System.out.println("  0. Voltar");
            int opcao = lerInteiro("Opcao: ");
            switch (opcao) {
                case 1: criarChamado(); break;
                case 2: verFilaEspera(); break;
                case 3: atenderProximo(); break;
                case 4: verEmAtendimento(); break;
                case 5: adicionarObservacao(); break;
                case 6: concluirChamado(); break;
                case 0: voltar = true; break;
                default: erro("Opcao invalida.");
            }
        }
    }

    private void criarChamado() {
        System.out.println("\n-- Criar Chamado --");
        if (gerUsuarios.total() == 0) { erro("Cadastre ao menos um usuario antes."); return; }
        if (gerEquipamentos.total() == 0) { erro("Cadastre ao menos um equipamento antes."); return; }

        int idUsuario = lerInteiro("ID do solicitante: ");
        Usuario usuario = gerUsuarios.buscarPorId(idUsuario);
        if (usuario == null) { erro("Usuario nao encontrado."); return; }

        int idEquip = lerInteiro("ID do equipamento: ");
        Equipamento equipamento = gerEquipamentos.buscarPorId(idEquip);
        if (equipamento == null) { erro("Equipamento nao encontrado."); return; }

        String descricao = lerString("Descricao do problema: ");

        Chamado c = gerChamados.criarChamado(usuario, equipamento, descricao);
        sucesso("Chamado #" + c.getId() + " criado e adicionado a fila.");
    }

    private void verFilaEspera() {
        List<Chamado> fila = gerChamados.getFilaEspera().getAll();
        if (fila.isEmpty()) { info("Fila de espera vazia."); return; }
        System.out.println("\n-- Fila de Espera (ordem FIFO) -----------");
        System.out.printf("%-5s %-8s %-20s %-20s%n", "Pos.", "ID", "Criado em", "Solicitante");
        System.out.println("-".repeat(58));
        int pos = 1;
        for (Chamado c : fila) {
            System.out.printf("%-5d %-8d %-20s %-20s%n",
                    pos++,
                    c.getId(),
                    c.getDataCriacao().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                    c.getSolicitante().getNome());
        }
    }

    private void atenderProximo() {
        if (gerChamados.getFilaEspera().isEmpty()) {
            info("Fila vazia -- nenhum chamado aguardando.");
            return;
        }
        System.out.println("Proximo chamado: " + gerChamados.getFilaEspera().peek().resumo());
        String tecnico = lerString("Nome do tecnico responsavel: ");
        Chamado c = gerChamados.atenderProximo(tecnico);
        sucesso("Chamado #" + c.getId() + " em atendimento por " + tecnico + ".");
    }

    private void verEmAtendimento() {
        List<Chamado> lista = gerChamados.getEmAtendimento();
        if (lista.isEmpty()) { info("Nenhum chamado em atendimento."); return; }
        System.out.println("\n-- Em Atendimento ------------------------");
        lista.forEach(c -> System.out.println(c.resumo() + " | Tecnico: " + c.getTecnicoResponsavel()));
    }

    private void adicionarObservacao() {
        int id = lerInteiro("ID do chamado (em atendimento): ");
        String obs = lerString("Observacao: ");
        if (gerChamados.adicionarObservacao(id, obs)) sucesso("Observacao adicionada.");
        else erro("Chamado nao encontrado ou nao esta em atendimento.");
    }

    private void concluirChamado() {
        List<Chamado> emAt = gerChamados.getEmAtendimento();
        if (emAt.isEmpty()) { info("Nenhum chamado em atendimento."); return; }
        int id = lerInteiro("ID do chamado a concluir: ");
        System.out.println("  1. Resolver\n  2. Cancelar");
        int tipo = lerInteiro("Opcao: ");
        if (tipo != 1 && tipo != 2) { erro("Opcao invalida."); return; }
        String obs = lerString("Observacao final: ");
        boolean cancelar = (tipo == 2);
        if (gerChamados.concluirChamado(id, obs, cancelar))
            sucesso("Chamado #" + id + (cancelar ? " cancelado." : " resolvido.") + " -- arquivado no historico.");
        else
            erro("Chamado nao encontrado ou nao esta em atendimento.");
    }

    // ─────────────────────────────────────────────────────────────
    // MENU BUSCA
    // ─────────────────────────────────────────────────────────────

    private void menuBusca() {
        System.out.println("\n== BUSCA DE CHAMADOS =====================");
        System.out.println("  1. Buscar por ID (Arvore Binaria - O(log n))");
        System.out.println("  2. Filtrar por status");
        System.out.println("  3. Listar todos (inorder da BST)");
        System.out.println("  0. Voltar");
        int opcao = lerInteiro("Opcao: ");
        switch (opcao) {
            case 1: buscarPorId(); break;
            case 2: filtrarPorStatus(); break;
            case 3: listarTodosChamados(); break;
            case 0: break;
            default: erro("Opcao invalida.");
        }
    }

    private void buscarPorId() {
        int id = lerInteiro("ID do chamado: ");
        Chamado c = gerChamados.buscarPorId(id);
        if (c == null) erro("Chamado #" + id + " nao encontrado.");
        else System.out.println(c);
    }

    private void filtrarPorStatus() {
        System.out.println("  1. Aguardando  2. Em atendimento  3. Resolvido  4. Cancelado");
        int op = lerInteiro("Status: ");
        Status status;
        switch (op) {
            case 1: status = Status.AGUARDANDO; break;
            case 2: status = Status.EM_ATENDIMENTO; break;
            case 3: status = Status.RESOLVIDO; break;
            case 4: status = Status.CANCELADO; break;
            default: erro("Opcao invalida."); return;
        }
        List<Chamado> lista = gerChamados.filtrarPorStatus(status);
        if (lista.isEmpty()) { info("Nenhum chamado com status: " + status); return; }
        lista.forEach(c -> System.out.println(c.resumo()));
    }

    private void listarTodosChamados() {
        List<Chamado> lista = gerChamados.listarTodosOrdenados();
        if (lista.isEmpty()) { info("Nenhum chamado cadastrado."); return; }
        System.out.println("\n-- Todos os Chamados (ordenados por ID) --");
        System.out.printf("%-8s %-20s %-22s %-20s%n", "ID", "Status", "Criado em", "Solicitante");
        System.out.println("-".repeat(72));
        for (Chamado c : lista) {
            System.out.printf("%-8d %-20s %-22s %-20s%n",
                    c.getId(),
                    c.getStatus().getDescricao(),
                    c.getDataCriacao().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                    c.getSolicitante().getNome());
        }
    }

    // ─────────────────────────────────────────────────────────────
    // MENU HISTÓRICO
    // ─────────────────────────────────────────────────────────────

    private void menuHistorico() {
        System.out.println("\n== HISTORICO (PILHA - LIFO) ==============");
        System.out.printf("  Total no historico: %d chamados%n", gerChamados.totalNoHistorico());
        System.out.println("  1. Ver historico completo");
        System.out.println("  2. Ver ultimo chamado arquivado");
        System.out.println("  3. Limpar historico");
        System.out.println("  0. Voltar");
        int opcao = lerInteiro("Opcao: ");
        switch (opcao) {
            case 1:
                List<Chamado> hist = gerChamados.getHistorico().getAll();
                if (hist.isEmpty()) { info("Historico vazio."); break; }
                System.out.println("\n-- Historico (mais recente primeiro) -----");
                hist.forEach(c -> System.out.println(c.resumo()));
                break;
            case 2:
                if (gerChamados.getHistorico().isEmpty()) { info("Historico vazio."); break; }
                System.out.println(gerChamados.getHistorico().peek());
                break;
            case 3:
                gerChamados.getHistorico().limpar();
                sucesso("Historico limpo.");
                break;
            case 0: break;
            default: erro("Opcao invalida.");
        }
    }

    // ─────────────────────────────────────────────────────────────
    // RELATÓRIO E ÁRVORE
    // ─────────────────────────────────────────────────────────────

    private void menuRelatorio() {
        System.out.println();
        System.out.println(gerChamados.relatorio());
    }

    private void menuArvore() {
        System.out.println("\n== ARVORE BINARIA DE IDs =================");
        System.out.println("  Estrutura atual da BST (IDs dos chamados):\n");
        if (gerChamados.getIndicePorId().isEmpty()) {
            info("Nenhum chamado cadastrado.");
        } else {
            gerChamados.getIndicePorId().printTree();
            System.out.println();
            System.out.println("  Percurso Inorder (IDs crescentes): ");
            gerChamados.listarTodosOrdenados().forEach(c -> System.out.print(c.getId() + " "));
            System.out.println();
        }
    }

    // ─────────────────────────────────────────────────────────────
    // PERSISTÊNCIA
    // ─────────────────────────────────────────────────────────────

    private void salvarAntesDeSair() {
        Persistencia.salvar(gerUsuarios, gerEquipamentos, gerChamados);
        System.out.println("Encerrando sistema. Ate logo!");
    }

    // ─────────────────────────────────────────────────────────────
    // HELPERS DE LEITURA
    // ─────────────────────────────────────────────────────────────

    private int lerInteiro(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                erro("Digite apenas numeros inteiros.");
            }
        }
    }

    private String lerString(String prompt) {
        System.out.print(prompt);
        String valor = scanner.nextLine().trim();
        while (valor.isEmpty()) {
            erro("Campo obrigatorio.");
            System.out.print(prompt);
            valor = scanner.nextLine().trim();
        }
        return valor;
    }

    private String lerStringOpcional(String prompt, String padrao) {
        System.out.print(prompt);
        String valor = scanner.nextLine().trim();
        return valor.isEmpty() ? padrao : valor;
    }

    private TipoEquipamento lerTipoEquipamento() {
        System.out.println("  1.Computador 2.Notebook 3.Impressora 4.Monitor 5.Servidor 6.Roteador 7.Switch 8.Outro");
        while (true) {
            int op = lerInteiro("Tipo: ");
            try { return TipoEquipamento.fromInt(op); }
            catch (IllegalArgumentException e) { erro("Tipo invalido."); }
        }
    }

    private TipoEquipamento lerTipoEquipamentoOpcional(TipoEquipamento atual) {
        System.out.println("  1.Computador 2.Notebook 3.Impressora 4.Monitor 5.Servidor 6.Roteador 7.Switch 8.Outro (0=manter: " + atual + ")");
        int op = lerInteiro("Tipo [0=manter]: ");
        if (op == 0) return atual;
        try { return TipoEquipamento.fromInt(op); }
        catch (IllegalArgumentException e) { erro("Tipo invalido, mantendo o atual."); return atual; }
    }

    private void sucesso(String msg) { System.out.println("[OK] " + msg); }
    private void erro(String msg) { System.out.println("[ERRO] " + msg); }
    private void info(String msg) { System.out.println("[INFO] " + msg); }
}
