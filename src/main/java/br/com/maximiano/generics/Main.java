package br.com.maximiano.generics;

public class Main {

    public static void main(String[] args) {
        ListaDeCarros<Carro> lista = new ListaDeCarros<>();

        lista.adicionar(new Civic(150000));
        lista.adicionar(new Corolla(160000));

        for (Carro carro : lista.listar()) {
            System.out.println(carro.getNome() + " - R$ " + carro.getValor());
        }
    }
}