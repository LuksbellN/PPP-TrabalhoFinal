package quiz.framework;

public final class PontuacaoPorAcerto implements EstrategiaPontuacao {
    private final int pontosPorAcerto;

    public PontuacaoPorAcerto(int pontosPorAcerto) {
        if (pontosPorAcerto <= 0) {
            throw new IllegalArgumentException("Os pontos por acerto devem ser positivos.");
        }
        this.pontosPorAcerto = pontosPorAcerto;
    }

    @Override
    public int calcularPontos(boolean respostaCorreta) {
        return respostaCorreta ? pontosPorAcerto : 0;
    }
}

