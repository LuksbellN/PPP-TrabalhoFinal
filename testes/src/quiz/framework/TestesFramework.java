package quiz.framework;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public final class TestesFramework {
    private static int verificacoes;

    private TestesFramework() {
    }

    public static void main(String[] args) {
        testarFabricaEPergunta();
        testarEstrategias();
        testarTemplateEObserver();
        testarValidacoesDoQuiz();
        testarRemocaoDeObservador();

        System.out.println("Testes do framework: OK (" + verificacoes + " verificacoes)");
    }

    private static void testarFabricaEPergunta() {
        Pergunta pergunta = FabricaPerguntas.criar(
                "Quanto e 2 + 2?",
                2,
                "3",
                "4",
                "5");

        verificar(pergunta.getAlternativas().size() == 3, "A Factory deve criar todas as alternativas.");
        verificar(pergunta.estaCorreta(2), "A pergunta deve reconhecer a resposta correta.");
        verificar(!pergunta.estaCorreta(1), "A pergunta deve reconhecer uma resposta incorreta.");

        esperarExcecao(IllegalArgumentException.class,
                () -> FabricaPerguntas.criar(" ", 1, "A", "B"));
        esperarExcecao(IllegalArgumentException.class,
                () -> FabricaPerguntas.criar("Incompleta", 1, "A"));
        esperarExcecao(IllegalArgumentException.class,
                () -> FabricaPerguntas.criar("Indice invalido", 3, "A", "B"));
        esperarExcecao(IllegalArgumentException.class,
                () -> FabricaPerguntas.criar("Duplicada", 1, "A", "A"));
        esperarExcecao(IllegalArgumentException.class, () -> pergunta.estaCorreta(0));
    }

    private static void testarEstrategias() {
        EstrategiaPontuacao porAcerto = new PontuacaoPorAcerto(10);
        verificar(porAcerto.calcularPontos(true) == 10, "Acerto deve valer 10 pontos.");
        verificar(porAcerto.calcularPontos(false) == 0, "Erro nao deve pontuar na estrategia simples.");

        EstrategiaPontuacao comPenalidade = new PontuacaoComPenalidade(10, 5);
        verificar(comPenalidade.calcularPontos(true) == 10, "Acerto deve valer 10 pontos.");
        verificar(comPenalidade.calcularPontos(false) == -5, "Erro deve retirar 5 pontos.");

        esperarExcecao(IllegalArgumentException.class, () -> new PontuacaoPorAcerto(0));
        esperarExcecao(IllegalArgumentException.class, () -> new PontuacaoComPenalidade(10, 0));
    }

    private static void testarTemplateEObserver() {
        Pergunta primeira = FabricaPerguntas.criar("Primeira", 1, "Certa", "Errada");
        Pergunta segunda = FabricaPerguntas.criar("Segunda", 2, "Errada", "Certa");
        QuizTeste quiz = new QuizTeste(List.of(primeira, segunda));

        ExibicaoFalsa exibicaoAna = new ExibicaoFalsa(1, 2);
        ExibicaoFalsa exibicaoBeto = new ExibicaoFalsa(2, 1);
        Jogador ana = new Jogador("Ana", exibicaoAna, new PontuacaoPorAcerto(10));
        Jogador beto = new Jogador("Beto", exibicaoBeto, new PontuacaoComPenalidade(10, 5));

        quiz.adicionarObservador(ana);
        quiz.adicionarObservador(beto);
        quiz.executar();

        verificar(exibicaoAna.perguntasRecebidas.equals(List.of("Primeira", "Segunda")),
                "O Template deve manter a ordem das perguntas.");
        verificar(exibicaoBeto.perguntasRecebidas.equals(List.of("Primeira", "Segunda")),
                "Todos os observadores devem receber as mesmas perguntas.");
        verificar(ana.getResultado().getAcertos() == 2, "Ana deve possuir dois acertos.");
        verificar(ana.getResultado().getErros() == 0, "Ana nao deve possuir erros.");
        verificar(ana.getResultado().getPontuacao() == 20, "Ana deve totalizar 20 pontos.");
        verificar(beto.getResultado().getAcertos() == 0, "Beto nao deve possuir acertos.");
        verificar(beto.getResultado().getErros() == 2, "Beto deve possuir dois erros.");
        verificar(beto.getResultado().getPontuacao() == -10, "Beto deve totalizar -10 pontos.");
        verificar(exibicaoAna.resultadosExibidos == 1 && exibicaoBeto.resultadosExibidos == 1,
                "Cada resultado deve ser exibido uma unica vez.");

        exibicaoAna.adicionarRespostas(1, 2);
        exibicaoBeto.adicionarRespostas(2, 1);
        quiz.executar();
        verificar(ana.getResultado().getPontuacao() == 20,
                "Uma nova execucao deve reiniciar o resultado anterior.");
    }

    private static void testarValidacoesDoQuiz() {
        QuizTeste semJogador = new QuizTeste(List.of(
                FabricaPerguntas.criar("Pergunta", 1, "A", "B")));
        esperarExcecao(IllegalStateException.class, semJogador::executar);

        QuizTeste semPergunta = new QuizTeste(List.of());
        semPergunta.adicionarObservador(new Jogador(
                "Teste",
                new ExibicaoFalsa(1),
                new PontuacaoPorAcerto(10)));
        esperarExcecao(IllegalStateException.class, semPergunta::executar);
    }

    private static void testarRemocaoDeObservador() {
        Pergunta pergunta = FabricaPerguntas.criar("Pergunta", 1, "A", "B");
        QuizTeste quiz = new QuizTeste(List.of(pergunta));
        ExibicaoFalsa exibicaoRemovida = new ExibicaoFalsa(1);
        ExibicaoFalsa exibicaoAtiva = new ExibicaoFalsa(1);
        Jogador removido = new Jogador("Removido", exibicaoRemovida, new PontuacaoPorAcerto(10));
        Jogador ativo = new Jogador("Ativo", exibicaoAtiva, new PontuacaoPorAcerto(10));

        quiz.adicionarObservador(removido);
        quiz.adicionarObservador(ativo);
        verificar(quiz.removerObservador(removido), "Um observador registrado deve poder ser removido.");
        quiz.executar();

        verificar(exibicaoRemovida.perguntasRecebidas.isEmpty(),
                "O observador removido nao deve receber notificacoes.");
        verificar(exibicaoAtiva.perguntasRecebidas.size() == 1,
                "O observador ativo deve continuar recebendo notificacoes.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        verificacoes++;
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    private static void esperarExcecao(Class<? extends Throwable> tipo, Runnable acao) {
        verificacoes++;
        try {
            acao.run();
        } catch (Throwable erro) {
            if (tipo.isInstance(erro)) {
                return;
            }
            throw new AssertionError("Excecao inesperada: " + erro, erro);
        }
        throw new AssertionError("Era esperada uma excecao do tipo " + tipo.getSimpleName() + ".");
    }

    private static final class QuizTeste extends Quiz {
        private final List<Pergunta> perguntas;

        private QuizTeste(List<Pergunta> perguntas) {
            this.perguntas = perguntas;
        }

        @Override
        protected List<Pergunta> criarPerguntas() {
            return perguntas;
        }
    }

    private static final class ExibicaoFalsa implements ExibicaoQuiz {
        private final Queue<Integer> respostas = new ArrayDeque<>();
        private final List<String> perguntasRecebidas = new ArrayList<>();
        private int resultadosExibidos;

        private ExibicaoFalsa(Integer... respostas) {
            adicionarRespostas(respostas);
        }

        private void adicionarRespostas(Integer... novasRespostas) {
            respostas.addAll(Arrays.asList(novasRespostas));
        }

        @Override
        public int solicitarResposta(String nomeJogador, Pergunta pergunta) {
            perguntasRecebidas.add(pergunta.getEnunciado());
            if (respostas.isEmpty()) {
                throw new AssertionError("A exibicao falsa ficou sem respostas.");
            }
            return respostas.remove();
        }

        @Override
        public void exibirResultado(String nomeJogador, ResultadoQuiz resultado) {
            resultadosExibidos++;
        }
    }
}

