public class Aluno {
    private String nome;
    private int id;

    public Aluno(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }

    public String getNome() { return nome; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return "ALUNO: id = " + id + " -> nome = " + nome;
    }
}