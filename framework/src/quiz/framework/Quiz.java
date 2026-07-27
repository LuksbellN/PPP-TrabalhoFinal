package quiz.framework;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe base do framework. O metodo executar implementa o Template Method.
 */
public abstract class Quiz {
    private final List<ObservadorQuiz> observadores = new ArrayList<>();

    public final void adicionarObservador(ObservadorQuiz observador) {
        if (observador == null) {
            throw new IllegalArgumentException("O observador nao pode ser nulo.");
        }
        if (observadores.contains(observador)) {
            throw new IllegalArgumentException("O observador ja foi adicionado.");
        }
        observadores.add(observador);
    }

    public final boolean removerObservador(ObservadorQuiz observador) {
        return observadores.remove(observador);
    }

    /**
     * Template Method: subclasses definem as perguntas, mas nao alteram o fluxo.
     */
    public final void executar() {
        if (observadores.isEmpty()) {
            throw new IllegalStateException("Adicione pelo menos um jogador antes de executar o quiz.");
        }

        List<Pergunta> perguntasCriadas = criarPerguntas();
        if (perguntasCriadas == null || perguntasCriadas.isEmpty()) {
            throw new IllegalStateException("O quiz deve possuir pelo menos uma pergunta.");
        }
        if (perguntasCriadas.stream().anyMatch(pergunta -> pergunta == null)) {
            throw new IllegalStateException("A lista de perguntas nao pode conter valores nulos.");
        }

        List<Pergunta> perguntas = List.copyOf(perguntasCriadas);
        List<ObservadorQuiz> participantes = List.copyOf(observadores);

        participantes.forEach(ObservadorQuiz::aoIniciarQuiz);
        for (Pergunta pergunta : perguntas) {
            for (ObservadorQuiz participante : participantes) {
                participante.aoReceberPergunta(pergunta);
            }
        }
        participantes.forEach(ObservadorQuiz::aoFinalizarQuiz);
    }

    protected abstract List<Pergunta> criarPerguntas();
}

