package quiz.aplicacao.matematica;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import quiz.framework.FabricaPerguntas;
import quiz.framework.Pergunta;

public final class TesteExibicaoConsole {
    private TesteExibicaoConsole() {
    }

    public static void main(String[] args) throws Exception {
        String entradas = "texto\n9\n2\n";
        ByteArrayInputStream entrada = new ByteArrayInputStream(entradas.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream bytesSaida = new ByteArrayOutputStream();

        try (Scanner scanner = new Scanner(entrada);
                PrintStream saida = new PrintStream(bytesSaida, true, StandardCharsets.UTF_8)) {
            ExibicaoConsole exibicao = new ExibicaoConsole(scanner, saida);
            Pergunta pergunta = FabricaPerguntas.criar("Escolha B", 2, "A", "B", "C");
            int resposta = exibicao.solicitarResposta("Teste", pergunta);

            if (resposta != 2) {
                throw new AssertionError("A resposta valida deveria ser 2.");
            }
        }

        String textoSaida = bytesSaida.toString(StandardCharsets.UTF_8);
        int ocorrencias = textoSaida.split("Digite um numero entre 1 e 3\\.", -1).length - 1;
        if (ocorrencias != 2) {
            throw new AssertionError("A entrada invalida deveria ser recusada duas vezes.");
        }

        int limpezas = textoSaida.split("\u001B\\[H\u001B\\[2J", -1).length - 1;
        if (limpezas != 2) {
            throw new AssertionError("A tela deveria ser limpa no inicio e depois da resposta valida.");
        }

        System.out.println("Teste da exibicao de console: OK");
    }
}
