# Sistema de Suporte Técnico de Informática

Projeto acadêmico em Java demonstrando o uso de quatro estruturas de dados fundamentais aplicadas a um sistema real de gerenciamento de chamados de TI.

## Requisitos

- Java 8 ou superior
- Sem dependências externas

## Compilar

```bash
# Na raiz do projeto (ProjetoSuporteTecnico/)
mkdir -p bin
find src -name "*.java" | xargs javac -d bin
```

## Executar

```bash
java -cp bin principal.SistemaSuporteTecnico
```

## Estruturas de Dados Utilizadas

| Estrutura | Onde | Por quê |
|---|---|---|
| **Fila (Queue)** | `GerenciadorChamados.filaEspera` | Chamados atendidos na ordem de chegada — FIFO |
| **Pilha (Stack)** | `GerenciadorChamados.historico` | Último chamado resolvido é o primeiro consultado — LIFO |
| **Lista Ligada** | `GerenciadorUsuarios`, `GerenciadorEquipamentos` | Inserção/remoção eficiente sem realocação |
| **Árvore Binária (BST)** | `GerenciadorChamados.indicePorId` | Busca por ID em O(log n) — mais eficiente que lista linear |

## Estrutura do Projeto

```
src/
├── modelo/          — Entidades: Chamado, Usuario, Equipamento, enums
├── estruturas/      — Fila, Pilha, ListaLigada, ArvoreBinaria, Nos
├── servicos/        — Lógica de negócio: GerenciadorChamados/Usuarios/Equipamentos
├── ui/              — Interface textual: Menu
├── persistencia/    — Salvar/carregar dados: Persistencia
└── principal/       — Ponto de entrada: SistemaSuporteTecnico
dados/               — Arquivo de persistência gerado em runtime
```

## Fluxo de um Chamado

```
Criação → Fila (FIFO) → Em Atendimento → Pilha (histórico)
```

1. Usuário cria chamado → entra na Fila
2. Técnico chama "atender próximo" → sai da Fila, entra em atendimento
3. Técnico resolve/cancela → entra na Pilha (histórico)
4. Qualquer chamado (qualquer status) pode ser buscado pela Árvore Binária por ID

## Persistência

Os dados são salvos automaticamente ao sair (opção 0 do menu principal) no arquivo `dados/sistema.dat` via serialização Java, e carregados automaticamente ao iniciar.
