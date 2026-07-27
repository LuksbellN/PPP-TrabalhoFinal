package quiz.framework;

/**
 * Strategy usada para calcular os pontos de uma resposta.
 */
public interface EstrategiaPontuacao {
    int calcularPontos(boolean respostaCorreta);
}

