package academy.devdojo.maratonajava.exercicios.exercicioclasses.test;

import academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio.Jogador;
import academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio.Time;

public class JogadorTest01 {
    public static void main(String[] args) {
        Time time1 = new Time("Barcelona");
        Jogador jogador1 = new Jogador("Messi");
        Jogador jogador2 = new Jogador("Xavi");
        Jogador jogador3 = new Jogador("Iniesta");

        jogador1.setTime(time1);
        jogador2.setTime(time1);
        jogador3.setTime(time1);


        jogador1.imprime();
        System.out.println(" ");
        jogador2.imprime();
        System.out.println(" ");
        jogador3.imprime();





    }

}
