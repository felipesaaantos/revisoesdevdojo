package academy.devdojo.maratonajava.exercicios.exercicioclasses.test;

import academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.nome = "Kaique";
        funcionario.salarios = new double[]{1200.0, 1500.0, 2500.0};
        funcionario.idade = 22;


        funcionario.imprimeDados();


    }
}
