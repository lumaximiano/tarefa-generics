package br.com.maximiano.generics;

public abstract class Carro {
    private String nome;
    private double valor;

    public Carro(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }
}

