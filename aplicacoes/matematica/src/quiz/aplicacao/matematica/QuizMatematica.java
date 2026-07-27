package quiz.aplicacao.matematica;

import java.util.List;

import quiz.framework.FabricaPerguntas;
import quiz.framework.Pergunta;
import quiz.framework.Quiz;

public final class QuizMatematica extends Quiz {
    @Override
    protected List<Pergunta> criarPerguntas() {
        return List.of(
                FabricaPerguntas.criar(
                        "Quanto e 7 x 8?",
                        3,
                        "48",
                        "54",
                        "56",
                        "64"),
                FabricaPerguntas.criar(
                        "Qual e a raiz quadrada de 81?",
                        2,
                        "8",
                        "9",
                        "10",
                        "12"),
                FabricaPerguntas.criar(
                        "Quanto e 15% de 200?",
                        4,
                        "15",
                        "20",
                        "25",
                        "30"),
                FabricaPerguntas.criar(
                        "Qual e a soma dos angulos internos de um triangulo?",
                        1,
                        "180 graus",
                        "270 graus",
                        "300 graus",
                        "360 graus"),
                FabricaPerguntas.criar(
                        "Quanto e 2 elevado a quinta potencia?",
                        3,
                        "10",
                        "16",
                        "32",
                        "64"));
    }
}

