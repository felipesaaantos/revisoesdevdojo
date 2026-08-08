package academy.devdojo.maratonajava.exercicios.revisaoclassesabstratas.dominio;

public class Cachorro extends Mamifero {
    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void amamentar() {
        super.amamentar();
    }

    @Override
    public void emitirSom() {
        System.out.println("AUAU");
    }

    @Override
    public String toString() {
        return "Cachorro{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}
