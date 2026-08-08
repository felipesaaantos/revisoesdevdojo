package academy.devdojo.maratonajava.exercicios.revisao.dominio;

public class Aluno {
    private String nome;
    private Escola1 escola;

    public Aluno(String nome) {
        this.nome = nome;
    }



    public void imprime(){
        System.out.println(this.nome);

        if(this.escola == null) return;
        System.out.println(escola.getNome());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Escola1 getEscola() {
        return escola;
    }

    public void setEscola(Escola1 escola) {
        this.escola = escola;
    }
}
