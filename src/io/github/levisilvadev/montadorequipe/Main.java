package io.github.levisilvadev.montadorequipe;

import io.github.levisilvadev.montadorequipe.modelo.*;
import io.github.levisilvadev.montadorequipe.servico.GerenciadorPersonagens;

public class Main {
    public static void main(String[] args) {
        GerenciadorPersonagens gerenciador = new GerenciadorPersonagens();

        gerenciador.cadastrar(new PersonagemArco("Anastasya", 80, "Cryo"));
        gerenciador.cadastrar(new PersonagemCatalisador("Mitya", 80, "Electro"));
        gerenciador.cadastrar(new PersonagemEspada("Durin", 90, "Pyro"));
        gerenciador.cadastrar(new PersonagemEspadao("Varka", 90, "Anemo"));
        gerenciador.cadastrar(new PersonagemLanca("Illuga", 80, "Geo"));

        for (Personagem personagem : gerenciador.listar()) {
            System.out.println(" | Nome: " + personagem.getNome() + " | Nível: " + personagem.getNivel() + " | Elemento: " + personagem.getElemento() + " | Arma: " + personagem.getArma());

            if (personagem instanceof AtaqueADistancia) {
                System.out.println(((AtaqueADistancia)personagem).dispararAtaque());
            } else if (personagem instanceof AtaqueCorpoACorpo) {
                System.out.println(((AtaqueCorpoACorpo)personagem).executarCombo());
            }
        }
    }
}