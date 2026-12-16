package io.github.levisilvadev.montadorequipe.modelo;

import io.github.levisilvadev.montadorequipe.excecao.EquipeCheiaException;
import io.github.levisilvadev.montadorequipe.excecao.PersonagemNaoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class Equipe {
    private List<MembroEquipe> membros;

    public Equipe() {
        this.membros = new ArrayList<>();
    }

    public void adicionar(MembroEquipe membro) throws EquipeCheiaException {
        //TODO: validar limite de 4 membros (EquipeCheiaException) e validar se personagem já está na equipe (IllegalArgumentException)
    }

    public void remover(String nome) throws PersonagemNaoEncontradoException {
        //TODO: buscar pelo nome e remover; lançar exceção se não encontrar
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
