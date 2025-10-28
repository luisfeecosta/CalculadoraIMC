package br.seuNome.CalculadoraIMC;

public class DivisionByZeroLikeException extends RuntimeException {
    public DivisionByZeroLikeException(String message) {
        super(message);
    }
}