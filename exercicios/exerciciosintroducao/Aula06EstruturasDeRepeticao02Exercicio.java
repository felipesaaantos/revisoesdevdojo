package academy.devdojo.maratonajava.exercicios.exerciciosintroducao;

public class Aula06EstruturasDeRepeticao02Exercicio {
    public static void main(String[] args) {
        //Imprima todos os numeros pares de ate 1000

        int i;

        for(i = 0; i < 1000; i++){
            if(i % 2 == 0){
                System.out.println("Numeros pares: " + i);
            }

        }
    }
}
