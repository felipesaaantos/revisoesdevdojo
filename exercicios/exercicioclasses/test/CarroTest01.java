package academy.devdojo.maratonajava.exercicios.exercicioclasses.test;

import academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        Carro carro02 = new Carro();


        System.out.println("Test tipo de carros: ");
        System.out.println("------------------------");

        carro01.anoFabricacao = 2004;
        carro01.nome = "Celta";
        carro01.modelo = "Chevrolet";

        carro02.nome = "296 GTB/GTS";
        carro02.modelo = "Ferrari";
        carro02.anoFabricacao = 2011;

        System.out.println("Ano de fabricação: " + carro01.anoFabricacao + "\n" + "Nome: " + carro01.nome + "\n" + "Modelo: " + carro01.modelo);

        System.out.println("------------------------");

        System.out.println("Ano de fabricação: " + carro02.anoFabricacao + "\n" + "Nome: " + carro02.nome + "\n" + "Modelo: " + carro02.modelo);

    }
}
