package academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.dominio;

public class Gato extends Mamifero {
    public Gato(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void amamentar() {
        super.amamentar();
    }

    @Override
    public void emitirSom() {
        System.out.println("MIAU MIAU");
    }

    @Override
    public String toString() {
        return "Gato{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }

    @Override
    public void imprimir() {
        super.imprimir();
    }
}
