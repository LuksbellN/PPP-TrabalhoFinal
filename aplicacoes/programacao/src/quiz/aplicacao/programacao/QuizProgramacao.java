package quiz.aplicacao.programacao;

import java.util.List;

import quiz.framework.FabricaPerguntas;
import quiz.framework.Pergunta;
import quiz.framework.Quiz;

public final class QuizProgramacao extends Quiz {
    @Override
    protected List<Pergunta> criarPerguntas() {
        return List.of(
                FabricaPerguntas.criar(
                        "Qual palavra-chave indica heranca de classes em Java?",
                        2,
                        "implements",
                        "extends",
                        "inherits",
                        "super"),
                FabricaPerguntas.criar(
                        "Qual extensao identifica um arquivo compilado de bytecode Java?",
                        3,
                        ".java",
                        ".jar",
                        ".class",
                        ".exe"),
                FabricaPerguntas.criar(
                        "Qual tipo primitivo armazena verdadeiro ou falso?",
                        1,
                        "boolean",
                        "String",
                        "char",
                        "int"),
                FabricaPerguntas.criar(
                        "Qual metodo e o ponto de entrada tradicional de uma aplicacao Java?",
                        4,
                        "start",
                        "run",
                        "init",
                        "main"),
                FabricaPerguntas.criar(
                        "Qual modificador restringe um atributo a sua propria classe?",
                        2,
                        "public",
                        "private",
                        "protected",
                        "static"));
    }
}

