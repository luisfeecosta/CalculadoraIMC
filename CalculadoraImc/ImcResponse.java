package br.seuNome.CalculadoraIMC;

public class ImcResponse {
    private double imc;

    public ImcResponse(double imc) {
        this.imc = imc;
    }

    public double getImc() {
        return imc;
    }
}