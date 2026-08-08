package academy.devdojo.maratonajava.exercicios.revisao.test;

import academy.devdojo.maratonajava.exercicios.revisao.dominio.Escola;
import academy.devdojo.maratonajava.exercicios.revisao.dominio.Professor;

public class EscolaTest01 {
    public static void main(String[] args) {
        Professor professor1 = new Professor("Jiraya Sensei");
        Professor professor2 = new Professor("Kakashi");
        Professor[] professores = {professor1, professor2};
        Escola escola = new Escola("Konoha", professores);
        escola.imprime();

    }
}
