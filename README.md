# Montador de equipe estilo Genshin Impact

Projeto em Java para organizar personagens e montar equipes inspiradas em Genshin Impact. A proposta é permitir consultas e filtros por elemento e tipo de arma, além de atribuir uma função a cada personagem na equipe.

> **Status:** em desenvolvimento. A estrutura das classes e os ataques por tipo de arma já começaram a ser implementados; as buscas, os filtros e o gerenciamento completo de equipes ainda estão pendentes.

## Funcionalidades implementadas

- Cadastro e listagem de personagens em memória.
- Personagens com nome, nível, elemento e tipo de arma.
- Ataques de curta e longa distância definidos por interfaces.
- Demonstração no console com cadastro de personagens e exibição de seus dados e ataques.

## Próximas etapas

- Buscar personagens pelo nome e filtrar por elemento ou arma.
- Adicionar e remover personagens de uma equipe.
- Limitar a equipe a quatro integrantes e impedir personagens repetidos.
- Calcular o nível médio da equipe.

## Modelo do projeto

`Personagem` é uma classe abstrata, estendida por classes específicas para cada tipo de arma: espada, espadão, lança, arco e catalisador. O comportamento de ataque é representado pelas interfaces `AtaqueCorpoACorpo` e `AtaqueADistancia`.

A função de cada personagem — como DPS ou suporte — pertence ao vínculo com a equipe, representado por `MembroEquipe`, e não ao personagem em si.

## Diagrama de classes

![Diagrama de classes do projeto](docs/Montador%20de%20equipe%20estilo%20Genshin.drawio.png)

## Limitações conhecidas

O modelo atual considera uma categoria de arma por personagem e não possui tratamento específico para Viajante, Wriothesley e Tartaglia.

## Tecnologias

- Java 27
- IntelliJ IDEA

## Como executar

Abra o projeto no IntelliJ IDEA com o JDK configurado e execute a classe `Main`.
