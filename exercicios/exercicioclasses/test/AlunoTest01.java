package academy.devdojo.maratonajava.exercicios.exercicioclasses.test;

import academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio.Aluno;

public class AlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        for (double notas : aluno.getNotas()){
            System.out.println("notas = " + notas);
        }
    }

}
