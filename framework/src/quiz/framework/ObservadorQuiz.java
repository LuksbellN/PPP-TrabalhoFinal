package quiz.framework;

/**
 * Observer dos eventos produzidos pelo quiz.
 */
public interface ObservadorQuiz {
    void aoIniciarQuiz();

    void aoReceberPergunta(Pergunta pergunta);

    void aoFinalizarQuiz();
}

