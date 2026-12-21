package io.github.levisilvadev.montadorequipe.modelo;

public class PersonagemEspada extends Personagem implements AtaqueCorpoACorpo {
    public PersonagemEspada(String nome, int nivel, String elemento) {
        super(nome, nivel, elemento);
    }

    @Override
    public String getArma() {
        return "Espada";
    }

    @Override
    public String executarCombo() {
        return getNome() + " desfere cortes rápidos com sua espada.";
    }
}