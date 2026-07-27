package quiz.framework;

/**
 * Abstracao que impede o framework de depender de Swing ou console.
 */
public interface ExibicaoQuiz {
    int solicitarResposta(String nomeJogador, Pergunta pergunta);

    void exibirResultado(String nomeJogador, ResultadoQuiz resultado);
}

