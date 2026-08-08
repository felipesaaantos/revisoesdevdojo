package academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.dominio;

public abstract class Mamifero extends Animal {

    public Mamifero(String nome, int idade) {
        super(nome, idade);
    }


    public void imprimir(){
        System.out.println(this);
        emitirSom();
        amamentar();
        System.out.println("---------------");
    }


    public void amamentar(){
        System.out.println("Este animal amamenta!");
    }

}
