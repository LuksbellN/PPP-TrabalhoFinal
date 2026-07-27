package quiz.framework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Factory que centraliza a criacao e a validacao de perguntas.
 */
public final class FabricaPerguntas {
    private FabricaPerguntas() {
    }

    public static Pergunta criar(
            String enunciado,
            int numeroAlternativaCorreta,
            String... alternativas) {

        if (enunciado == null || enunciado.isBlank()) {
            throw new IllegalArgumentException("O enunciado nao pode ser vazio.");
        }
        if (alternativas == null || alternativas.length < 2) {
            throw new IllegalArgumentException("A pergunta deve possuir pelo menos duas alternativas.");
        }
        if (numeroAlternativaCorreta < 1 || numeroAlternativaCorreta > alternativas.length) {
            throw new IllegalArgumentException("A alternativa correta deve estar entre 1 e o total de alternativas.");
        }

        List<String> alternativasValidadas = new ArrayList<>();
        Set<String> alternativasUnicas = new HashSet<>();

        for (String alternativa : alternativas) {
            if (alternativa == null || alternativa.isBlank()) {
                throw new IllegalArgumentException("As alternativas nao podem ser vazias.");
            }

            String alternativaLimpa = alternativa.trim();
            if (!alternativasUnicas.add(alternativaLimpa)) {
                throw new IllegalArgumentException("As alternativas nao podem ser repetidas.");
            }
            alternativasValidadas.add(alternativaLimpa);
        }

        return new Pergunta(enunciado.trim(), alternativasValidadas, numeroAlternativaCorreta);
    }
}

