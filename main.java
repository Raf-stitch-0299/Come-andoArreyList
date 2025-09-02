package br.com.alura.screenmatch.exercicio;

import br.com.alura.screenmatch.modelos.Filme;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

        ArrayList<pessoa> ListaDePessoas = new ArrayList<>();
        pessoa pessoa1 = new pessoa("Akemi", 18);
        pessoa pessoa2 = new pessoa("Rodrigo", 30);
        pessoa pessoa3 = new pessoa("Patinhas", 35);

        ListaDePessoas.add(pessoa1);
        ListaDePessoas.add(pessoa2);
        ListaDePessoas.add(pessoa3);

        System.out.println(" Tamanho da lista " + ListaDePessoas.size());
        System.out.println("Primeiro filme " + ListaDePessoas.get(0));

        System.out.println("Lista de Pessoas:");
        for (pessoa pessoa : ListaDePessoas) {
            System.out.println(pessoa);
        }


    }
}
