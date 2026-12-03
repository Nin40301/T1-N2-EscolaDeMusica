# EscolaDeMusica

Programa em console, em Java, que monta uma pequena orquestra e demonstra herança e polimorfismo. Projeto da disciplina de Programação Orientada a Objetos.

## O que faz

O `main` cria 4 instrumentos — violão clássico (6 cordas), piano de cauda (88 teclas), bateria acústica (5 peças) e saxofone alto (latão) — e roda uma apresentação:

1. **Afinação** — cada instrumento afina do seu jeito.
2. **Execução** — cada instrumento toca do seu jeito.
3. **Informações** — cada instrumento mostra seus dados.
4. **Estatísticas** — conta quantos instrumentos há de cada tipo.

Cada tipo de instrumento é uma subclasse de `InstrumentosMusicais` e sobrescreve os comportamentos de afinar, tocar e mostrar informações.

## Stack

- **Java 21**
- **Maven** (sem dependências externas)

## Estrutura

```
EscolaDeMusica/
└── src/main/java/ucb/estudo/poo/
    ├── InstrumentosMusicais.java  # Classe base
    ├── ViolaoExercicio.java       # Violão
    ├── PianoExercicio.java        # Piano
    ├── BateriaExercicio.java      # Bateria
    ├── SaxofoneExercicio.java     # Saxofone
    └── EscolaDeMusica.java        # Ponto de entrada (monta a orquestra)
```

## Como executar

```bash
mvn compile exec:java
```

## Licença

Projeto acadêmico, sem licença definida.
