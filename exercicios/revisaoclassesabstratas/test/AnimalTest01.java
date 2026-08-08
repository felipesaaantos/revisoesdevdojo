package academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.test;

import academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.dominio.Cachorro;
import academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.dominio.Gato;
import academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.dominio.Mamifero;

public class AnimalTest01 {
    public static void main(String[] args) {
        Gato gato1  = new Gato("Thor", 20);
        Gato gato2  = new Gato("Wanda", 25);
        Cachorro cachorro1 = new Cachorro("Capitao", 23);

        Mamifero[] mamifero = {gato1, gato2, cachorro1};

        for (Mamifero mamiferos : mamifero){
            mamiferos.imprimir();
        }





    }
}
