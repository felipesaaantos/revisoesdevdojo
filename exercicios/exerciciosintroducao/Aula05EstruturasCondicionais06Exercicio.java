package academy.devdojo.maratonajava.exercicios.exerciciosintroducao;

public class Aula05EstruturasCondicionais06Exercicio {
    public static void main(String[] args) {
        //Dado os valores de 1 a 7, imprima se é dia util ou final de semana
        //1 é considerado domingo

        int dia = 5;

        switch (dia) {
            case 1:
                System.out.println("Domingo, Fim de semana!");
                break;

            case 2:
                System.out.println("Segunda, Dia útil!");
                break;

            case 3:
                System.out.println("Terça, Dia útil!");
                break;

            case 4:
                System.out.println("Quarta, Dia útil");
                break;

            case 5:
                System.out.println("Quinta, Dia útil");
                break;

            case 6:
                System.out.println("Sexta, Dia útil");
                break;

            case 7:
                System.out.println("Sabado, Fim de semana!");
                break;

            default:
                System.out.println("Opçao invalida!");
                break;
        }


    }
}
