package io.github.levisilvadev.montadorequipe.modelo;

public class PersonagemCatalisador extends Personagem implements AtaqueADistancia {
    public PersonagemCatalisador(String nome, int nivel, String elemento) {
        super(nome, nivel, elemento);
    }

    @Override
    public String getArma() {
        return "Catalisador";
    }

    @Override
    public String dispararAtaque() {
        return getNome() + " desfere uma sequência de golpes mágicos do elemento " + getElemento() + ".";
    }
}