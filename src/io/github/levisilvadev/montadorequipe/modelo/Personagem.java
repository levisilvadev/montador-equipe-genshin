package io.github.levisilvadev.montadorequipe.modelo;

public abstract class Personagem {
    private String nome;
    private int  nivel;
    private String elemento;

    public Personagem(String nome, int nivel, String elemento) {
        this.nome = nome;
        this.nivel = nivel;
        this.elemento = elemento;
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public String getElemento() {
        return elemento;
    }

    public abstract String getArma();
}
