package quiz.aplicacao.matematica;

import java.io.PrintStream;
import java.util.Objects;
import java.util.Scanner;

import quiz.framework.ExibicaoQuiz;
import quiz.framework.Pergunta;
import quiz.framework.ResultadoQuiz;

public final class ExibicaoConsole implements ExibicaoQuiz {
    private static final String COMANDO_LIMPAR_TELA = "\u001B[H\u001B[2J";

    private final Scanner entrada;
    private final PrintStream saida;

    public ExibicaoConsole(Scanner entrada, PrintStream saida) {
        this.entrada = Objects.requireNonNull(entrada, "A entrada e obrigatoria.");
        this.saida = Objects.requireNonNull(saida, "A saida e obrigatoria.");
    }

    public void exibirCabecalho() {
        saida.println("========================================");
        saida.println("       QUIZ MULTIPLAYER DE MATEMATICA");
        saida.println("========================================");
        saida.println("Dois jogadores responderao as mesmas perguntas.");
        saida.println("Acerto: +10 pontos | Erro: -5 pontos");
        saida.println("A tela sera limpa depois de cada resposta.");
    }

    public String solicitarNome(int numeroJogador) {
        while (true) {
            saida.print("Nome do jogador " + numeroJogador + ": ");
            String nome = lerLinha();
            if (!nome.isBlank()) {
                return nome.trim();
            }
            saida.println("O nome nao pode ser vazio.");
        }
    }

    @Override
    public int solicitarResposta(String nomeJogador, Pergunta pergunta) {
        limparTela();
        saida.println("Vez de " + nomeJogador);
        saida.println(pergunta.getEnunciado());

        for (int indice = 0; indice < pergunta.getAlternativas().size(); indice++) {
            saida.println((indice + 1) + ") " + pergunta.getAlternativas().get(indice));
        }

        while (true) {
            saida.print("Resposta: ");
            String texto = lerLinha().trim();
            try {
                int numero = Integer.parseInt(texto);
                if (numero >= 1 && numero <= pergunta.getAlternativas().size()) {
                    limparTela();
                    return numero;
                }
            } catch (NumberFormatException exception) {
                // A mesma mensagem serve para texto e numero fora do intervalo.
            }
            saida.println("Digite um numero entre 1 e " + pergunta.getAlternativas().size() + ".");
        }
    }

    @Override
    public void exibirResultado(String nomeJogador, ResultadoQuiz resultado) {
        saida.println();
        saida.println("Resultado de " + nomeJogador);
        saida.println("Acertos: " + resultado.getAcertos());
        saida.println("Erros: " + resultado.getErros());
        saida.println("Pontuacao final: " + resultado.getPontuacao());
    }

    private String lerLinha() {
        if (!entrada.hasNextLine()) {
            throw new IllegalStateException("A entrada foi encerrada antes do fim do quiz.");
        }
        return entrada.nextLine();
    }

    private void limparTela() {
        saida.print(COMANDO_LIMPAR_TELA);
        saida.flush();
    }
}
