package quiz.aplicacao.programacao;

import java.awt.BorderLayout;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import quiz.framework.ExibicaoQuiz;
import quiz.framework.Pergunta;
import quiz.framework.ResultadoQuiz;

public final class ExibicaoSwing implements ExibicaoQuiz {
    public String solicitarNome() {
        String nome = JOptionPane.showInputDialog(
                null,
                "Digite o nome do jogador:",
                "Quiz de Programacao",
                JOptionPane.QUESTION_MESSAGE);

        if (nome == null || nome.isBlank()) {
            return "Jogador";
        }
        return nome.trim();
    }

    @Override
    public int solicitarResposta(String nomeJogador, Pergunta pergunta) {
        ButtonGroup grupo = new ButtonGroup();
        JPanel alternativas = new JPanel();
        alternativas.setLayout(new BoxLayout(alternativas, BoxLayout.Y_AXIS));

        for (int indice = 0; indice < pergunta.getAlternativas().size(); indice++) {
            int numero = indice + 1;
            JRadioButton botao = new JRadioButton(numero + ") " + pergunta.getAlternativas().get(indice));
            botao.setActionCommand(String.valueOf(numero));
            grupo.add(botao);
            alternativas.add(botao);
        }

        JPanel painel = new JPanel(new BorderLayout(0, 12));
        painel.add(new JLabel("<html><b>" + pergunta.getEnunciado() + "</b></html>"), BorderLayout.NORTH);
        painel.add(alternativas, BorderLayout.CENTER);

        while (true) {
            int opcao = JOptionPane.showConfirmDialog(
                    null,
                    painel,
                    "Vez de " + nomeJogador,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (opcao != JOptionPane.OK_OPTION) {
                throw new QuizCanceladoException();
            }
            if (grupo.getSelection() != null) {
                return Integer.parseInt(grupo.getSelection().getActionCommand());
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Selecione uma alternativa antes de confirmar.",
                    "Resposta obrigatoria",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    @Override
    public void exibirResultado(String nomeJogador, ResultadoQuiz resultado) {
        String mensagem = "Resultado de " + nomeJogador
                + "\n\nAcertos: " + resultado.getAcertos()
                + "\nErros: " + resultado.getErros()
                + "\nPontuacao final: " + resultado.getPontuacao();

        JOptionPane.showMessageDialog(
                null,
                mensagem,
                "Resultado final",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void exibirCancelamento() {
        JOptionPane.showMessageDialog(
                null,
                "Quiz cancelado.",
                "Quiz de Programacao",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

