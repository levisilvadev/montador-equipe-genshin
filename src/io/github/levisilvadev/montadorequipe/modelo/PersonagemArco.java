package io.github.levisilvadev.montadorequipe.modelo;

public class PersonagemArco extends Personagem implements AtaqueADistancia {
    public PersonagemArco(String nome, int nivel, String elemento) {
        super(nome, nivel, elemento);
    }

    @Override
    public String getArma() {
        return "Arco";
    }

    @Override
    public String dispararAtaque() {
        return getNome() + " executa um Tiro com Mira preciso e canaliza o elemento " + getElemento() + ".";
    }
}