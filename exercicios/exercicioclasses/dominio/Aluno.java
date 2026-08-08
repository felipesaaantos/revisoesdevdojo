package academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio;

public class Aluno {
    private String nome;
    private double[] notas;

    {
        this.notas = new double[]{7.5, 8.0, 9.5, 10.0};

    }

    public Aluno(String nome) {
        this.nome = nome;
    }

    public Aluno() {
        for (double nota : this.notas){
            System.out.println(nota);
        }

    }

    public String getNome() {
        return nome;
    }

    public double[] getNotas() {
        return notas;
    }
}
