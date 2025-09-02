package br.com.alura.screenmatch.exercicio;

public class pessoa {
    private String nome ;
    private int idade ;

    public pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }



    public String toString(){
        return " O pato mais rico, o meu tio  " + nome + " rico a mais de  " + idade;
    }

}
