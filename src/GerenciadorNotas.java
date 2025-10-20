import java.util.*;

    public class GerenciadorNotas {
        private Map<Integer, List<Matricula>> matriculas;
        private GerenciadorAlunos gerenciadorAlunos;
        private GerenciadorDisciplinas gerenciadorDisciplinas;
        private Scanner scanner;

        public GerenciadorNotas(GerenciadorAlunos gerenciadorAlunos, GerenciadorDisciplinas gerenciadorDisciplinas, Scanner scanner) {
            this.matriculas = new HashMap<>();
            this.gerenciadorAlunos = gerenciadorAlunos;
            this.gerenciadorDisciplinas = gerenciadorDisciplinas;
            this.scanner = scanner;
        }

        public void gerenciarNotas() {
            System.out.println("Escolha a opção:");
            System.out.println("1 - Adicionar matrícula/nota");
            System.out.println("2 - Exibir histórico do aluno");
            System.out.println("3 - Calcular média do aluno");
            System.out.println("4 - Top N estudantes por média");
            int op = scanner.nextInt();

            switch (op) {
                case 1 -> adicionarMatriculaInput();
                case 2 -> exibirHistoricoAluno();
                case 3 -> calcularMediaAluno();
                case 4 -> topNEstudantes();
                default -> System.out.println("Opção inválida!");
            }
        }

        public void adicionarMatricula(int idEstudante, String codigoDisciplina, double nota) {
            Matricula matricula = new Matricula(idEstudante, codigoDisciplina, nota);
            matriculas.computeIfAbsent(idEstudante, k -> new ArrayList<>()).add(matricula);
        }

        private void adicionarMatriculaInput() {
            System.out.println("Digite o ID do estudante:");
            int id = scanner.nextInt();
            scanner.nextLine();

            if (gerenciadorAlunos.buscarAlunoPorId(id) == null) {
                System.out.println("Aluno não encontrado!");
                return;
            }

            System.out.println("Digite o código da disciplina:");
            String codigo = scanner.nextLine();

            if (!gerenciadorDisciplinas.disciplinaExiste(codigo)) {
                System.out.println("Disciplina não encontrada!");
                return;
            }

            System.out.println("Digite a nota:");
            double nota = scanner.nextDouble();

            adicionarMatricula(id, codigo, nota);
            System.out.println("Matrícula/Nota adicionada com sucesso!");
        }

        public List<Matricula> obterMatriculas(int idEstudante) {
            return matriculas.getOrDefault(idEstudante, new ArrayList<>());
        }

        public Optional<Double> obterNota(int idEstudante, String codigoDisciplina) {
            List<Matricula> mats = obterMatriculas(idEstudante);
            return mats.stream()
                    .filter(m -> m.getCodigoDisciplina().equals(codigoDisciplina))
                    .map(Matricula::getNota)
                    .findFirst();
        }

        public void removerMatricula(int idEstudante, String codigoDisciplina) {
            List<Matricula> mats = matriculas.get(idEstudante);
            if (mats != null) {
                mats.removeIf(m -> m.getCodigoDisciplina().equals(codigoDisciplina));
            }
        }

        public double mediaDoEstudante(int idEstudante) {
            List<Matricula> mats = obterMatriculas(idEstudante);
            if (mats.isEmpty()) return 0.0;
            return mats.stream().mapToDouble(Matricula::getNota).average().orElse(0.0);
        }

        public double mediaDaDisciplina(String codigoDisciplina) {
            double soma = 0;
            int count = 0;
            for (List<Matricula> mats : matriculas.values()) {
                for (Matricula m : mats) {
                    if (m.getCodigoDisciplina().equals(codigoDisciplina)) {
                        soma += m.getNota();
                        count++;
                    }
                }
            }
            return count > 0 ? soma / count : 0.0;
        }

        public List<Aluno> topNEstudantesPorMedia(int N) {
            List<Aluno> todosAlunos = gerenciadorAlunos.getTodosAlunos();

            return todosAlunos.stream()
                    .filter(aluno -> !obterMatriculas(aluno.getId()).isEmpty())
                    .sorted((a1, a2) -> Double.compare(mediaDoEstudante(a2.getId()), mediaDoEstudante(a1.getId())))
                    .limit(N)
                    .toList();
        }

        private void exibirHistoricoAluno() {
            System.out.println("Digite o ID do aluno:");
            int id = scanner.nextInt();
            double media = mediaDoEstudante(id);
            System.out.println("\n=== HISTÓRICO DO ALUNO ===");
            System.out.printf("Média Geral: %.1f\n", media);
            List<Matricula> mats = obterMatriculas(id);
            for (Matricula mat : mats) {
                System.out.println(mat);
            }
        }

        private void calcularMediaAluno() {
            System.out.println("Digite o ID do aluno:");
            int id = scanner.nextInt();
            double media = mediaDoEstudante(id);
            System.out.printf("Média do aluno: %.1f\n", media);
        }

        private void topNEstudantes() {
            System.out.println("Digite o valor de N:");
            int N = scanner.nextInt();
            List<Aluno> top = topNEstudantesPorMedia(N);
            System.out.println("\n=== TOP " + N + " ESTUDANTES ===");
            for (int i = 0; i < top.size(); i++) {
                Aluno aluno = top.get(i);
                double media = mediaDoEstudante(aluno.getId());
                System.out.printf("%d. %s - Média: %.1f\n", i+1, aluno.getNome(), media);
            }
        }
    }

