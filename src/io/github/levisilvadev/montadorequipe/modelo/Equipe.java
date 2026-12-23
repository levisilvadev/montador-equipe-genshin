package io.github.levisilvadev.montadorequipe.modelo;

import io.github.levisilvadev.montadorequipe.excecao.EquipeCheiaException;
import io.github.levisilvadev.montadorequipe.excecao.PersonagemNaoEncontradoException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Equipe {
    private List<MembroEquipe> membros;

    public Equipe() {
        this.membros = new ArrayList<>();
    }

    public void adicionar(MembroEquipe membro) throws EquipeCheiaException {
        String nomeNovo = membro.getPersonagem().getNome();

        for (MembroEquipe membroExistente : membros) {
            String nomeExistente = membroExistente.getPersonagem().getNome();

            if (nomeExistente.equalsIgnoreCase(nomeNovo)) {
                throw new IllegalArgumentException("Personagem já está na equipe: " + nomeNovo);
            }
        }

        if (membros.size() >= 4) {
            throw new EquipeCheiaException("A equipe já possui 4 membros.");
        }

        membros.add(membro);
    }

    public void remover(String nome) throws PersonagemNaoEncontradoException {
        Iterator<MembroEquipe> iterator = membros.iterator();

        while (iterator.hasNext()) {
            MembroEquipe membro = iterator.next();

            if (membro.getPersonagem().getNome().equalsIgnoreCase(nome)) {
                iterator.remove();
                return;
            }
        }

        throw new PersonagemNaoEncontradoException("Personagem não encontrado: " + nome);
    }

    public double nivelMedio() {
        if (membros.isEmpty()) {
            return 0.0;
        }

        int soma = 0;
        for (MembroEquipe membro : membros) {
            soma += membro.getPersonagem().getNivel();
        }

        return (double) soma / membros.size();
    }
}
