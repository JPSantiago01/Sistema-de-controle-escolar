import java.util.*;

public class GerenciadorDisciplinas {
    private Set<Disciplina> disciplinas;
    private Scanner scanner;

    public GerenciadorDisciplinas(Scanner scanner) {
        this.disciplinas = new HashSet<>();
        this.scanner = scanner;
    }

    public void gerenciarDisciplinas() {
        System.out.println("Escolha a opção:");
        System.out.println("1 - Exibir disciplinas");
        System.out.println("2 - Adicionar disciplina");
        System.out.println("3 - Remover disciplina");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1 -> exibirDisciplinas();
            case 2 -> adicionarDisciplina();
            case 3 -> removerDisciplina();
            default -> System.out.println("Opção inválida!");
        }
    }

    private void exibirDisciplinas() {
        if (disciplinas.isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
            return;
        }
        System.out.println("\n=== DISCIPLINAS DISPONÍVEIS ===");
        for (Disciplina disc : disciplinas) {
            System.out.println("Código: " + disc.getCodigo() + " - " + disc.getNome());
        }
    }

    private void adicionarDisciplina() {
        System.out.println("Digite o código da disciplina:");
        String codigo = scanner.nextLine();
        System.out.println("Digite o nome da disciplina:");
        String nome = scanner.nextLine();

        Disciplina novaDisciplina = new Disciplina(codigo, nome);
        if (disciplinas.add(novaDisciplina)) {
            System.out.println("Disciplina adicionada com sucesso!");
        } else {
            System.out.println("Disciplina já existe!");
        }
    }

    private void removerDisciplina() {
        exibirDisciplinas();
        System.out.println("Digite o código da disciplina a remover:");
        String codigo = scanner.nextLine();

        boolean removida = disciplinas.removeIf(disc -> disc.getCodigo().equals(codigo));
        if (removida) {
            System.out.println("Disciplina removida com sucesso!");
        } else {
            System.out.println("Disciplina não encontrada!");
        }
    }

    public boolean disciplinaExiste(String codigo) {
        return disciplinas.stream().anyMatch(disc -> disc.getCodigo().equals(codigo));
    }

    public Set<Disciplina> getDisciplinas() {
        return disciplinas;
    }
}
