import java.util.*;

public class SistemaAcademico {
    private ArrayList<Aluno> alunosA;
    private ArrayList<Aluno> alunosB;
    private ArrayList<Aluno> alunosC;
    private GerenciadorAlunos gerenciadorAlunos;
    private GerenciadorDisciplinas gerenciadorDisciplinas;
    private GerenciadorNotas gerenciadorNotas;
    private Scanner scanner;

    public SistemaAcademico() {
        this.alunosA = new ArrayList<>();
        this.alunosB = new ArrayList<>();
        this.alunosC = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void inicializarDados() {
        // Inicializar alunos da turma A
        alunosA.add(new Aluno("Herbert", 1000));
        alunosA.add(new Aluno("Daniela", 1001));
        alunosA.add(new Aluno("Gabriela", 1002));
        alunosA.add(new Aluno("Joana", 1003));
        alunosA.add(new Aluno("Simon", 1004));
        alunosA.add(new Aluno("Hugo", 1005));
        alunosA.add(new Aluno("Juvenal", 1006));
        alunosA.add(new Aluno("Maria", 1007));
        alunosA.add(new Aluno("Ísis", 1008));

        // Inicializar alunos da turma B
        alunosB.add(new Aluno("Kakashi", 2000));
        alunosB.add(new Aluno("Pocoyo", 2002));
        alunosB.add(new Aluno("Zoro", 2003));
        alunosB.add(new Aluno("Naruto", 2004));
        alunosB.add(new Aluno("Goku", 2005));
        alunosB.add(new Aluno("Escanor", 2006));
        alunosB.add(new Aluno("Ippo", 2007));
        alunosB.add(new Aluno("Mahito", 2008));

        // Inicializar alunos da turma C
        alunosC.add(new Aluno("Higor", 3001));
        alunosC.add(new Aluno("Denis", 3002));
        alunosC.add(new Aluno("Gabriel", 3003));
        alunosC.add(new Aluno("John", 3004));
        alunosC.add(new Aluno("Sebastião", 3005));
        alunosC.add(new Aluno("Henrique", 3006));
        alunosC.add(new Aluno("Bernardo", 3007));
        alunosC.add(new Aluno("Roger", 3008));

        // Inicializar gerenciadores
        this.gerenciadorAlunos = new GerenciadorAlunos(alunosA, alunosB, alunosC, scanner);
        this.gerenciadorDisciplinas = new GerenciadorDisciplinas(scanner);
        this.gerenciadorNotas = new GerenciadorNotas(gerenciadorAlunos, gerenciadorDisciplinas, scanner);
    }

    public void executar() {
        int op;

        do {
            System.out.println("\n============ MENU =============");
            System.out.println("| 1 - Gerenciar Lista de Alunos |");
            System.out.println("| 2 - Gerenciar Disciplinas     |");
            System.out.println("| 3 - Gerenciar Notas           |");
            System.out.println("| 4 - Sair                      |");
            System.out.println("Escolha uma opção:");

            op = scanner.nextInt();

            switch (op) {
                case 1 -> gerenciarAlunos();
                case 2 -> gerenciadorDisciplinas.gerenciarDisciplinas();
                case 3 -> gerenciadorNotas.gerenciarNotas();
                case 4 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (op != 4);

        scanner.close();
    }

    private void gerenciarAlunos() {
        System.out.println("|Qual ação você deseja fazer?|");
        System.out.println("|1 - Exibir listas das turma |");
        System.out.println("|2 - Remover aluno           |");
        System.out.println("|3 - Buscar aluno            |");
        System.out.println("|4 - Adicionar aluno         |");
        System.out.println("|5 - Ordenar alunos          |");
        int opt = scanner.nextInt();
        scanner.nextLine();

        switch (opt) {
            case 1 -> gerenciadorAlunos.exibirAlunos();
            case 2 -> gerenciadorAlunos.removerAluno();
            case 3 -> gerenciadorAlunos.buscarAluno();
            case 4 -> gerenciadorAlunos.adicionarAluno();
            case 5 -> gerenciadorAlunos.ordenarAlunosAlfabeticamente();
        }
    }
}
