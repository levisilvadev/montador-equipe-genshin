# ⚔️ Montador de equipe estilo Genshin Impact

Projeto em Java para cadastrar personagens e montar equipes inspiradas em Genshin Impact, com consultas e filtros por elemento e tipo de arma.

## ✨ Funcionalidades da V1

- Cadastro e listagem de personagens em memória.
- Busca de personagens por nome, sem diferenciar maiúsculas de minúsculas.
- Filtros por elemento e tipo de arma.
- Ataques de curta e longa distância definidos por interfaces.
- Montagem de equipes com até quatro membros.
- Atribuição de uma função, como DPS ou suporte, a cada integrante.
- Prevenção de personagens repetidos na equipe.
- Remoção de integrantes por nome.
- Cálculo do nível médio da equipe.
- Uso de coleções para armazenar personagens e integrantes da equipe.
- Exceções para equipe cheia e personagem não encontrado.

## 💻 Exemplo de saída

Trecho do que a classe `Main` mostra no console:

```text
 | Nome: Durin | Nível: 90 | Elemento: Pyro | Arma: Espada
Durin desfere cortes rápidos com sua espada.
...

Personagens do elemento Pyro:
Durin
Arlecchino

Personagens que usam Lança:
Illuga
Arlecchino

Erro de duplicidade: Personagem já está na equipe: Mitya
Erro de equipe cheia: A equipe já possui 4 membros.
Erro de busca: Personagem não encontrado: Zhongli
Nível médio: 82.5
```

## 🧩 Modelo do projeto

`Personagem` é uma classe abstrata, estendida por classes específicas para cada tipo de arma: espada, espadão, lança, arco e catalisador. O comportamento de ataque é definido pelas interfaces `AtaqueCorpoACorpo` e `AtaqueADistancia`.

A função do personagem pertence a `MembroEquipe`, que associa um personagem a uma função dentro da equipe. O catálogo de personagens é mantido em memória pelo `GerenciadorPersonagens`.

A tentativa de adicionar um personagem repetido à equipe lança `IllegalArgumentException`. A equipe cheia e a busca ou remoção de um personagem inexistente são sinalizadas, respectivamente, por `EquipeCheiaException` e `PersonagemNaoEncontradoException`.

## 🗺️ Diagrama de classes

![Diagrama de classes do projeto](docs/Montador%20de%20equipe%20estilo%20Genshin.drawio.png)

## 🛠️ Tecnologias

- Java 27
- IntelliJ IDEA

## ▶️ Como executar

Abra o projeto no IntelliJ IDEA com o JDK configurado e execute a classe `Main`.

Ou pelo terminal, na raiz do projeto:

```text
javac -encoding UTF-8 -d out -sourcepath src src/io/github/levisilvadev/montadorequipe/Main.java
java -cp out io.github.levisilvadev.montadorequipe.Main
```

## ⚠️ Limitações conhecidas

- A equipe ainda não oferece uma funcionalidade para listar seus integrantes.
- A busca por arma diferencia letras com e sem acento: por exemplo, `"Lança"` encontra a arma, mas `"Lanca"` não.
- Viajante, Wriothesley e Tartaglia não têm tratamento específico porque as particularidades de suas mecânicas não são representadas pelo modelo atual, que associa cada personagem a uma arma e a um comportamento de ataque fixos.
- Os dados são mantidos apenas em memória; não há persistência em arquivos ou banco de dados.
- O catálogo aceita personagens repetidos; a verificação de duplicidade existe apenas na equipe.
- A demonstração usa dados fixos na classe `Main` e mostra o resultado no console; não há entrada do usuário.

## 🚀 Versões

### V1 — POO

A primeira versão foi desenvolvida com os conceitos de Programação Orientada a Objetos estudados na faculdade, como classes abstratas, herança, interfaces, encapsulamento, exceções e coleções.

### V2 — Java moderno

Planejada para janeiro de 2027, durante os estudos de Java moderno. Entre as evoluções previstas está transformar `MembroEquipe` em um `record`.

---

Projeto de estudo feito por fã, sem vínculo com a HoYoverse.
