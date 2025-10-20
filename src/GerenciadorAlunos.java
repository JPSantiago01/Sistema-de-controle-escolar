import java.util.*;

public class GerenciadorAlunos {
    private ArrayList<Aluno> alunosA;
    private ArrayList<Aluno> alunosB;
    private ArrayList<Aluno> alunosC;
    private Scanner scanner;

    public GerenciadorAlunos(ArrayList<Aluno> alunosA, ArrayList<Aluno> alunosB, ArrayList<Aluno> alunosC, Scanner scanner) {
        this.alunosA = alunosA;
        this.alunosB = alunosB;
        this.alunosC = alunosC;
        this.scanner = scanner;
    }

    public void buscarAluno() {
        System.out.println("Digite o NOME do aluno:");
        String nomeBusca = scanner.nextLine();
        boolean achado = false;

        System.out.println("\n=== RESULTADOS DA BUSCA ===");
        achado = buscarNaTurma(alunosA, nomeBusca, "A") || achado;
        achado = buscarNaTurma(alunosB, nomeBusca, "B") || achado;
        achado = buscarNaTurma(alunosC, nomeBusca, "C") || achado;

        if (!achado) System.out.println("Aluno não encontrado!");
    }

    private boolean buscarNaTurma(ArrayList<Aluno> turma, String nome, String turmaNome) {
        boolean encontrado = false;
        for (Aluno aluno : turma) {
            if (aluno.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Encontrado na TURMA " + turmaNome + ": " + aluno);
                encontrado = true;
            }
        }
        return encontrado;
    }

    public void adicionarAluno() {
        System.out.println("Em qual turma adicionar?");
        System.out.println("1 - Turma A\n2 - Turma B\n3 - Turma C");
        int opAdd = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o nome do aluno:");
        String nomeAdd = scanner.nextLine();

        switch (opAdd) {
            case 1 -> adicionarAlunoComIDAutomatico(alunosA, nomeAdd, "A");
            case 2 -> adicionarAlunoComIDAutomatico(alunosB, nomeAdd, "B");
            case 3 -> adicionarAlunoComIDAutomatico(alunosC, nomeAdd, "C");
            default -> System.out.println("Turma inválida!");
        }
    }

    private void adicionarAlunoComIDAutomatico(ArrayList<Aluno> lista, String nome, String turma) {
        int novoID = gerarProximoID(lista, turma);
        lista.add(new Aluno(nome, novoID));
        System.out.println("Aluno " + nome + " adicionado na turma " + turma + " com ID: " + novoID);
    }

    private int gerarProximoID(ArrayList<Aluno> lista, String turma) {
        if (lista.isEmpty()) {
            return switch (turma) {
                case "A" -> 1000;
                case "B" -> 2000;
                case "C" -> 3000;
                default -> 1;
            };
        }
        return lista.stream().mapToInt(Aluno::getId).max().orElse(0) + 1;
    }

    public void removerAluno() {
        System.out.println("De qual turma remover?");
        System.out.println("1 - Turma A\n2 - Turma B\n3 - Turma C");
        int opRem = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o NOME do Aluno:");
        String nomeRemover = scanner.nextLine();

        boolean removido = switch (opRem) {
            case 1 -> removerAlunoDaLista(alunosA, nomeRemover);
            case 2 -> removerAlunoDaLista(alunosB, nomeRemover);
            case 3 -> removerAlunoDaLista(alunosC, nomeRemover);
            default -> false;
        };

        if (!removido) System.out.println("Aluno não encontrado!");
    }

    private boolean removerAlunoDaLista(ArrayList<Aluno> lista, String nome) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNome().equalsIgnoreCase(nome)) {
                Aluno alunoRemovido = lista.remove(i);
                System.out.println("Aluno |" + alunoRemovido + "| removido");
                return true;
            }
        }
        return false;
    }

    public void exibirAlunos() {
        System.out.println("Qual turma exibir?");
        System.out.println("1 - Turma A\n2 - Turma B\n3 - Turma C\n4 - Todas");
        int opExb = scanner.nextInt();

        switch (opExb) {
            case 1 -> exibirTurma(alunosA, "A");
            case 2 -> exibirTurma(alunosB, "B");
            case 3 -> exibirTurma(alunosC, "C");
            case 4 -> {
                exibirTurma(alunosA, "A");
                exibirTurma(alunosB, "B");
                exibirTurma(alunosC, "C");
            }
            default -> System.out.println("Opção inválida!");
        }
    }

    private void exibirTurma(ArrayList<Aluno> lista, String turma) {
        System.out.println("\nTURMA " + turma + ":");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Posição - " + i + " " + lista.get(i));
        }
    }

    public void ordenarAlunosAlfabeticamente() {
        System.out.println("Qual turma ordenar?");
        System.out.println("1 - Turma A\n2 - Turma B\n3 - Turma C\n4 - Todas");
        int opOrdenar = scanner.nextInt();

        switch (opOrdenar) {
            case 1 -> ordenarEExibir(alunosA, "A");
            case 2 -> ordenarEExibir(alunosB, "B");
            case 3 -> ordenarEExibir(alunosC, "C");
            case 4 -> {
                ordenarEExibir(alunosA, "A");
                ordenarEExibir(alunosB, "B");
                ordenarEExibir(alunosC, "C");
            }
            default -> System.out.println("Opção inválida!");
        }
    }

    private void ordenarEExibir(ArrayList<Aluno> lista, String turma) {
        if (lista.isEmpty()) {
            System.out.println("Turma " + turma + " vazia!");
            return;
        }
        lista.sort((a1, a2) -> a1.getNome().compareToIgnoreCase(a2.getNome()));
        exibirTurma(lista, turma);
    }

    public List<Aluno> getTodosAlunos() {
        List<Aluno> todos = new ArrayList<>();
        todos.addAll(alunosA);
        todos.addAll(alunosB);
        todos.addAll(alunosC);
        return todos;
    }

    public Aluno buscarAlunoPorId(int id) {
        return getTodosAlunos().stream()
                .filter(aluno -> aluno.getId() == id)
                .findFirst()
                .orElse(null);
    }
}