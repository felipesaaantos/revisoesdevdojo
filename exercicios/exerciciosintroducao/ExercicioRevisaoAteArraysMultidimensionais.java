package academy.devdojo.maratonajava.exercicios.exerciciosintroducao;

public class ExercicioRevisaoAteArraysMultidimensionais {
    public static void main(String[] args) {

        double[][] notas = {
                {7.5, 8.0},
                {5.0, 6.5},
                {9.0, 10.0}
        };



        for (int i = 0; i < notas.length; i++) {
            double somaNotas = 0;
            System.out.println("aluno " + (i+1));


            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Nota :" + notas[i][j]);
                somaNotas += notas[i][j];

            }

            double media = somaNotas / notas[i].length;
            System.out.println("Media: " + media);

            if (media < 5) {
                System.out.println("Reprovado!");
            } else if (media < 7) {
                System.out.println("Recuperaçao!");
            } else {
                System.out.println("Passou com certeza!");
            }
            System.out.println("------------------------------------");


        }



    }
}
