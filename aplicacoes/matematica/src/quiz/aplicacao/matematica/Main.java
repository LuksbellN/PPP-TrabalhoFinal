package quiz.aplicacao.matematica;

import java.util.Scanner;

import quiz.framework.EstrategiaPontuacao;
import quiz.framework.Jogador;
import quiz.framework.PontuacaoComPenalidade;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            ExibicaoConsole exibicao = new ExibicaoConsole(entrada, System.out);
            exibicao.exibirCabecalho();

            String primeiroJogador = exibicao.solicitarNome(1);
            String segundoJogador;
            do {
                segundoJogador = exibicao.solicitarNome(2);
                if (segundoJogador.equalsIgnoreCase(primeiroJogador)) {
                    System.out.println("Use um nome diferente para o segundo jogador.");
                }
            } while (segundoJogador.equalsIgnoreCase(primeiroJogador));

            EstrategiaPontuacao estrategia = new PontuacaoComPenalidade(10, 5);
            QuizMatematica quiz = new QuizMatematica();
            quiz.adicionarObservador(new Jogador(primeiroJogador, exibicao, estrategia));
            quiz.adicionarObservador(new Jogador(segundoJogador, exibicao, estrategia));
            quiz.executar();
        }
    }
}
