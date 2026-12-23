package io.github.levisilvadev.montadorequipe.modelo;

public class PersonagemEspadao extends Personagem implements AtaqueCorpoACorpo {
    public PersonagemEspadao(String nome, int nivel, String elemento) {
        super(nome, nivel, elemento);
    }

    @Override
    public String getArma() {
        return "Espadão";
    }

    @Override
    public String executarCombo() {
        return getNome() + " desfere um golpe amplo e pesado com seu espadão.";
    }
}