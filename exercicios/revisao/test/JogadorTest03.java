package academy.devdojo.maratonajava.exercicios.revisao.test;

import academy.devdojo.maratonajava.exercicios.revisao.dominio.Jogador;
import academy.devdojo.maratonajava.exercicios.revisao.dominio.Time;

public class JogadorTest03 {
    public static void main(String[] args) {
        Jogador jogador = new Jogador("Cafu");
        Jogador jogador2 = new Jogador("Pelé");
        Time time = new Time("Brasil");

        Jogador[] jogadores = {jogador, jogador2};

        jogador.setTime(time);
        jogador2.setTime(time);
        time.setJogadores(jogadores);

        System.out.println(" --- Jogadores --- ");
        jogador.imprime();

        System.out.println(" --- Times --- ");
        time.imprime();

    }
}
