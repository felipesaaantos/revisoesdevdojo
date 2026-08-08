package academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio;

public class Funcionario {
    public String nome;
    public int idade;
    public double[] salarios;


    public void imprimeDados() {
        if (salarios == null) {
            return;
        }

        System.out.println(this.nome);
        System.out.println(this.idade);

        imprimirMedia();
    }

    public void imprimirMedia() {
        double media = 0;

        for (double salario : salarios) {
            if (salarios == null) {
                return;
            }
            media += salario;


        }
        media /= salarios.length;
        System.out.printf("A media dos salarios e: %.2f", media);
    }


}
