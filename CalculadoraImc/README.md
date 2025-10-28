# Calculadora IMC - Spring Boot

## Estrutura do Projeto
```
src/
  main/
    java/
      br/seuNome/CalculadoraIMC/
        - CalculadoraImcApplication.java (classe principal)
        - ImcController.java (REST controller)
        - ImcService.java (lógica de negócio)
        - ImcValidator.java (validações)
        - GlobalExceptionHandler.java (tratamento de exceções)
        - ImcResponse.java (DTO resposta)
        - ImcClassificacaoResponse.java (DTO resposta com classificação)
        - InvalidWeightException.java (exceção peso inválido)
        - InvalidHeightException.java (exceção altura inválida)
        - DivisionByZeroLikeException.java (exceção divisão por zero)
    resources/
      - application.properties
pom.xml
```

## Como executar

### Pré-requisitos
- Java 11+
- Maven 3.6+

### Executar
```bash
mvn spring-boot:run
```

### Endpoints
- GET /imc?peso=70&altura=1.75 - Calcula IMC
- GET /imc/classificacao?peso=70&altura=1.75 - Calcula IMC com classificação

### Exemplo de uso
```
http://localhost:8080/imc?peso=70&altura=1.75
http://localhost:8080/imc/classificacao?peso=70&altura=1.75
```