package academy.devdojo.maratonajava.exercicios.revisao.dominio;

public class Escola1 {
    private String nome;
    private Aluno[] alunos;

    public Escola1(String nome) {
        this.nome = nome;
    }

    public void imprime() {
        System.out.println(this.nome);
        if (alunos == null) return;
        for (Aluno aluno : alunos) {
            System.out.println(aluno.getNome());
        }

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public void setAlunos(Aluno[] alunos) {
        this.alunos = alunos;
    }
}
