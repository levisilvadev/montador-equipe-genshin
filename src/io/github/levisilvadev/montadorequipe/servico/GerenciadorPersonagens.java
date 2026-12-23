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
        for (Personagem personagem : personagens) {
            if (personagem.getNome().equalsIgnoreCase(nome)) {
                return personagem;
            }
        }

        throw new PersonagemNaoEncontradoException("Personagem não encontrado: " + nome);
    }

    public List<Personagem> filtrarPorElemento(String elemento) {
        List<Personagem> resultado = new ArrayList<>();

        for (Personagem personagem : personagens) {
            if (personagem.getElemento().equalsIgnoreCase(elemento)) {
                resultado.add(personagem);
            }
        }

        return resultado;
    }

    public List<Personagem> filtrarPorArma(String arma) {
        List<Personagem> resultado = new ArrayList<>();

        for (Personagem personagem : personagens) {
            if (personagem.getArma().equalsIgnoreCase(arma)) {
                resultado.add(personagem);
            }
        }

        return resultado;
    }
}