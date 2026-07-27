package quiz.framework;

import java.util.List;

/**
 * Representa uma pergunta de multipla escolha imutavel.
 */
public final class Pergunta {
    private final String enunciado;
    private final List<String> alternativas;
    private final int numeroAlternativaCorreta;

    Pergunta(String enunciado, List<String> alternativas, int numeroAlternativaCorreta) {
        this.enunciado = enunciado;
        this.alternativas = List.copyOf(alternativas);
        this.numeroAlternativaCorreta = numeroAlternativaCorreta;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public List<String> getAlternativas() {
        return alternativas;
    }

    public boolean estaCorreta(int numeroAlternativa) {
        if (numeroAlternativa < 1 || numeroAlternativa > alternativas.size()) {
            throw new IllegalArgumentException("Numero de alternativa fora do intervalo permitido.");
        }
        return numeroAlternativa == numeroAlternativaCorreta;
    }
}

