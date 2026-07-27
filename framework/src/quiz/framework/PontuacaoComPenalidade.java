package quiz.framework;

public final class PontuacaoComPenalidade implements EstrategiaPontuacao {
    private final int pontosPorAcerto;
    private final int penalidadePorErro;

    public PontuacaoComPenalidade(int pontosPorAcerto, int penalidadePorErro) {
        if (pontosPorAcerto <= 0 || penalidadePorErro <= 0) {
            throw new IllegalArgumentException("Pontos e penalidade devem ser positivos.");
        }
        this.pontosPorAcerto = pontosPorAcerto;
        this.penalidadePorErro = penalidadePorErro;
    }

    @Override
    public int calcularPontos(boolean respostaCorreta) {
        return respostaCorreta ? pontosPorAcerto : -penalidadePorErro;
    }
}

