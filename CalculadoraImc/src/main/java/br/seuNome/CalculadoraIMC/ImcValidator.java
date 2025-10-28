package br.seuNome.CalculadoraIMC;

public class ImcValidator {

    private static final double ALTURA_MIN = 0.5;
    private static final double ALTURA_MAX = 2.5;
    private static final double PESO_MIN = 2.0;
    private static final double PESO_MAX = 400.0;

    public static void validarAltura(double altura) {
        if (altura <= 0) {
            throw new DivisionByZeroLikeException("Altura deve ser maior que zero.");
        }
        if (altura < ALTURA_MIN || altura > ALTURA_MAX) {
            throw new InvalidHeightException("Altura deve estar entre " + ALTURA_MIN + " e " + ALTURA_MAX + " metros.");
        }
    }

    public static void validarPeso(double peso) {
        if (peso <= 0) {
            throw new InvalidWeightException("Peso deve ser maior que zero.");
        }
        if (peso < PESO_MIN || peso > PESO_MAX) {
            throw new InvalidWeightException("Peso deve estar entre " + PESO_MIN + " e " + PESO_MAX + " kg.");
        }
    }
}