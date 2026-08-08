package academy.devdojo.maratonajava.exercicios.exercicioclasses.dominio;

public class Pessoa {
    private String nome;
    private int idade;
    private char sexo;
    private double salario;


    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.sexo);
        System.out.println(this.salario);
        calcularSalarioAnual();
    }

    public void calcularSalarioAnual() {
        double salarioAnual = this.salario * 12;
        System.out.println("Seu salario anual e: " + salarioAnual);


    }

    public void setSalario(double salario){
        if (salario < 0){
            System.out.println("Salario invalido!");
            return;
        }
        this.salario = salario;
    }


    public void setIdade(int idade) {
        if (idade < 0 || idade > 120) {
            System.out.println("Idade invalida!");
            return;
        }
        this.idade = idade;

    }

    public void setNome(String nome) {
        this.nome = nome;

    }

    public void setSexo(char sexo) {
        if (sexo != 'M' && sexo != 'F') {
            System.out.println("Sexo Invalido!");
            return;
        }
        this.sexo = sexo;

    }


    public double getSalario(){
        return this.salario;
    }

    public int getIdade() {
        return this.idade;
    }

    public String getNome() {
        return this.nome;
    }

    public char getSexo() {
        return this.sexo;
    }

}
