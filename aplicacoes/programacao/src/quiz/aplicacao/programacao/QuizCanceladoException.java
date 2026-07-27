package quiz.aplicacao.programacao;

public final class QuizCanceladoException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public QuizCanceladoException() {
        super("Quiz cancelado pelo usuario.");
    }
}
