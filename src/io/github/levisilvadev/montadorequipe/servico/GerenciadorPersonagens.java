package io.github.levisilvadev.montadorequipe.servico;

import io.github.levisilvadev.montadorequipe.excecao.PersonagemNaoEncontradoException;
import io.github.levisilvadev.montadorequipe.modelo.Personagem;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorPersonagens {
    private List<Personagem> personagens;

    public GerenciadorPersonagens() {
        this.personagens = new ArrayList<>();
    }

    public void cadastrar(Personagem personagem) {
        this.personagens.add(personagem);
    }

    public List<Personagem> listar() {
        return new ArrayList<>(personagens);
    }

    public Personagem buscarPorNome(String nome) throws PersonagemNaoEncontradoException {
        return null; //TODO: buscar na lista ou lançar PersonagemNaoEncontradoException
    }

    public List<Personagem> filtrarPorElemento(String elemento) {
        return new ArrayList<>(); //TODO: filtrar por elemento
    }

    public List<Personagem> filtrarPorArma(String arma) {
        return new ArrayList<>(); //TODO: filtrar por arma
    }
}
