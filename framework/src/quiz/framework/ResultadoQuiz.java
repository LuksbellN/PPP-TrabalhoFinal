package quiz.framework;

/**
 * Resultado individual mantido pelo framework.
 */
public final class ResultadoQuiz {
    private int acertos;
    private int erros;
    private int pontuacao;

    void reiniciar() {
        acertos = 0;
        erros = 0;
        pontuacao = 0;
    }

    void registrarResposta(boolean correta, int pontos) {
        if (correta) {
            acertos++;
        } else {
            erros++;
        }
        pontuacao += pontos;
    }

    public int getAcertos() {
        return acertos;
    }

    public int getErros() {
        return erros;
    }

    public int getPontuacao() {
        return pontuacao;
    }
}

