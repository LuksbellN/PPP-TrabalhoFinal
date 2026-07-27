package quiz.aplicacao.programacao;

import javax.swing.SwingUtilities;

import quiz.framework.Jogador;
import quiz.framework.PontuacaoPorAcerto;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ExibicaoSwing exibicao = new ExibicaoSwing();
            String nome = exibicao.solicitarNome();

            QuizProgramacao quiz = new QuizProgramacao();
            quiz.adicionarObservador(new Jogador(nome, exibicao, new PontuacaoPorAcerto(10)));

            try {
                quiz.executar();
            } catch (QuizCanceladoException exception) {
                exibicao.exibirCancelamento();
            }
        });
    }
}

