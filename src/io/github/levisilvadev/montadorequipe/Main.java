package io.github.levisilvadev.montadorequipe;

import io.github.levisilvadev.montadorequipe.excecao.EquipeCheiaException;
import io.github.levisilvadev.montadorequipe.excecao.PersonagemNaoEncontradoException;
import io.github.levisilvadev.montadorequipe.modelo.*;
import io.github.levisilvadev.montadorequipe.servico.GerenciadorPersonagens;

public class Main {
    public static void main(String[] args) {
        GerenciadorPersonagens gerenciador = new GerenciadorPersonagens();

        Personagem anastasya = new PersonagemArco("Anastasya", 80, "Cryo");
        Personagem mitya = new PersonagemCatalisador("Mitya", 80, "Electro");
        Personagem durin = new PersonagemEspada("Durin", 90, "Pyro");
        Personagem varka = new PersonagemEspadao("Varka", 90, "Anemo");
        Personagem illuga = new PersonagemLanca("Illuga", 80, "Geo");
        Personagem arlecchino = new PersonagemLanca("Arlecchino", 90, "Pyro");

        gerenciador.cadastrar(anastasya);
        gerenciador.cadastrar(mitya);
        gerenciador.cadastrar(durin);
        gerenciador.cadastrar(varka);
        gerenciador.cadastrar(illuga);
        gerenciador.cadastrar(arlecchino);

        for (Personagem personagem : gerenciador.listar()) {
            System.out.println(" | Nome: " + personagem.getNome() + " | Nível: " + personagem.getNivel() + " | Elemento: " + personagem.getElemento() + " | Arma: " + personagem.getArma());

            if (personagem instanceof AtaqueADistancia) {
                System.out.println(((AtaqueADistancia)personagem).dispararAtaque());
            } else if (personagem instanceof AtaqueCorpoACorpo) {
                System.out.println(((AtaqueCorpoACorpo)personagem).executarCombo());
            }
        }

        System.out.println("\nPersonagens do elemento Pyro:");
        for (Personagem personagem : gerenciador.filtrarPorElemento("Pyro")) {
            System.out.println(personagem.getNome());
        }

        System.out.println("\nPersonagens que usam Lança:");
        for (Personagem personagem : gerenciador.filtrarPorArma("Lança")) {
            System.out.println(personagem.getNome());
        }

        Equipe equipe = new Equipe();

        try {
            equipe.adicionar(new MembroEquipe(anastasya, "Suporte"));
            equipe.adicionar(new MembroEquipe(mitya, "Sub-DPS"));
            equipe.adicionar(new MembroEquipe(durin, "DPS"));
            equipe.adicionar(new MembroEquipe(varka, "DPS"));
        } catch (EquipeCheiaException e) {
            System.out.println("Erro ao montar a equipe inicial: " + e.getMessage());
        }

        try {
            equipe.adicionar(new MembroEquipe(mitya, "Sub-DPS"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de duplicidade: " + e.getMessage());
        } catch (EquipeCheiaException e) {
            System.out.println("Erro de equipe cheia: " + e.getMessage());
        }

        try {
            equipe.adicionar(new MembroEquipe(illuga, "Suporte"));
        } catch (EquipeCheiaException e) {
            System.out.println("Erro de equipe cheia: " + e.getMessage());
        }

        try {
            gerenciador.buscarPorNome("Zhongli");
        } catch (PersonagemNaoEncontradoException e) {
            System.out.println("Erro de busca: " + e.getMessage());
        }

        try {
            equipe.remover("Varka");
            equipe.adicionar(new MembroEquipe(illuga, "Suporte"));
            System.out.println("Nível médio: " + equipe.nivelMedio());
        } catch (PersonagemNaoEncontradoException e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        } catch (EquipeCheiaException e) {
            System.out.println("Erro ao adicionar: " + e.getMessage());
        }
    }
}