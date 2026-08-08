package academy.devdojo.maratonajava.exercicios.exerciciosintroducao;

public class ExercicioEstruturasCondicionais01 {
    public static void main(String[] args) {
        //meu exercicio aleatorio (imposto do canadá)

        // salario <= 53.359 - 15%
        // salario >= 53.360 && salario < 106717 - 20.5%
        // senao - 26%

        double salarioAnual1;
        double faixaImp1 = 15.0/100;
        double faixaImp2 = 20.5/100;
        double faixaImp3 = 26.0/100;
        double valorImposto1;

        salarioAnual1 = 500000;

        if(salarioAnual1 <= 53359){
            valorImposto1 = faixaImp1 * salarioAnual1;
        } else if (salarioAnual1 >= 53360 && salarioAnual1 <= 106717) {
            valorImposto1 = faixaImp2 * salarioAnual1;
        }
        else {
            valorImposto1 = faixaImp3 * salarioAnual1;
        }

        System.out.println("o valor do seu imposto e de: " + valorImposto1);
     }
    }

