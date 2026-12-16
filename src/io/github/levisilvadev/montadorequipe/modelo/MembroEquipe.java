package io.github.levisilvadev.montadorequipe.modelo;

public class MembroEquipe {
    private Personagem personagem;
    private String funcao;

    public MembroEquipe(Personagem personagem, String funcao) {
        this.personagem = personagem;
        this.funcao = funcao;
    }

    public Personagem getPersonagem() {
        return personagem;
    }

    public String getFuncao() {
        return funcao;
    }
}
