package br.seuNome.CalculadoraIMC;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidWeightException.class)
    public ResponseEntity<String> handleInvalidWeight(InvalidWeightException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

    @ExceptionHandler(InvalidHeightException.class)
    public ResponseEntity<String> handleInvalidHeight(InvalidHeightException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

    @ExceptionHandler(DivisionByZeroLikeException.class)
    public ResponseEntity<String> handleDivisionByZero(DivisionByZeroLikeException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
}