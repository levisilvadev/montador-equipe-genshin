package io.github.levisilvadev.montadorequipe.modelo;

public class PersonagemLanca extends Personagem implements AtaqueCorpoACorpo {
    public PersonagemLanca(String nome, int nivel, String elemento) {
        super(nome, nivel, elemento);
    }

    @Override
    public String getArma() {
        return "Lanca";
    }

    @Override
    public String executarCombo() {
        return getNome() + " avança com uma sequência de estocadas de lança.";
    }
}