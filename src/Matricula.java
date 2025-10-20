public class Matricula {
    private int idEstudante;
    private String codigoDisciplina;
    private double nota;

    public Matricula(int idEstudante, String codigoDisciplina, double nota) {
        this.idEstudante = idEstudante;
        this.codigoDisciplina = codigoDisciplina;
        this.nota = nota;
    }

    public int getIdEstudante() { return idEstudante; }
    public String getCodigoDisciplina() { return codigoDisciplina; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    @Override
    public String toString() {
        return String.format("Disciplina: %s, Nota: %.1f", codigoDisciplina, nota);
    }
}