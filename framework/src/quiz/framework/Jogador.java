package quiz.framework;

import java.util.Objects;

/**
 * Observador concreto que responde perguntas e controla seu proprio resultado.
 */
public final class Jogador implements ObservadorQuiz {
    private final String nome;
    private final ExibicaoQuiz exibicao;
    private final EstrategiaPontuacao estrategiaPontuacao;
    private final ResultadoQuiz resultado = new ResultadoQuiz();

    public Jogador(String nome, ExibicaoQuiz exibicao, EstrategiaPontuacao estrategiaPontuacao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do jogador nao pode ser vazio.");
        }
        this.nome = nome.trim();
        this.exibicao = Objects.requireNonNull(exibicao, "A exibicao e obrigatoria.");
        this.estrategiaPontuacao = Objects.requireNonNull(
                estrategiaPontuacao,
                "A estrategia de pontuacao e obrigatoria.");
    }

    @Override
    public void aoIniciarQuiz() {
        resultado.reiniciar();
    }

    @Override
    public void aoReceberPergunta(Pergunta pergunta) {
        int numeroResposta = exibicao.solicitarResposta(nome, pergunta);
        boolean correta = pergunta.estaCorreta(numeroResposta);
        int pontos = estrategiaPontuacao.calcularPontos(correta);
        resultado.registrarResposta(correta, pontos);
    }

    @Override
    public void aoFinalizarQuiz() {
        exibicao.exibirResultado(nome, resultado);
    }

    public String getNome() {
        return nome;
    }

    public ResultadoQuiz getResultado() {
        return resultado;
    }
}

