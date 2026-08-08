package academy.devdojo.maratonajava.exercicios.revisao.test;

import academy.devdojo.maratonajava.exercicios.revisao.dominio.Aluno;
import academy.devdojo.maratonajava.exercicios.revisao.dominio.Escola1;

public class EscolaTest02 {
    public static void main(String[] args) {
        Escola1 escola = new Escola1("Devdojo Academy");
        Aluno aluno = new Aluno("Naruto");
        Aluno aluno2 = new Aluno("Sasuke");

        Aluno[] alunos = {aluno, aluno2};

        aluno.setEscola(escola);
        aluno2.setEscola(escola);
        escola.setAlunos(alunos);



        System.out.println("--- Alunos ---");
        for (Aluno alunos1 : alunos){

        alunos1.imprime();
        }


        System.out.println("--- Escola ---");
        escola.imprime();


    }
}
