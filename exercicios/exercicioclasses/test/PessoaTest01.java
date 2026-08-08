package academy.devdojo.maratonajava.exercicios.exercicioclasses.test;

import academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio.Pessoa;

public class PessoaTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Naruto Uzumaki");
        pessoa.setIdade(18);
        pessoa.setSalario(2500.5);
        pessoa.setSexo('M');
        pessoa.imprime();
    }
}
