package br.seuNome.CalculadoraIMC;

public class ImcClassificacaoResponse {
    private double imc;
    private String classificacao;
    private String sugestao;

    public ImcClassificacaoResponse(double imc, String classificacao, String sugestao) {
        this.imc = imc;
        this.classificacao = classificacao;
        this.sugestao = sugestao;
    }

    public double getImc() {
        return imc;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public String getSugestao() {
        return sugestao;
    }
}