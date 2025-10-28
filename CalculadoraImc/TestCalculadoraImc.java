package br.seuNome.CalculadoraIMC;

public class TestCalculadoraImc {
    
    public static void main(String[] args) {
        ImcService imcService = new ImcService();
        
        System.out.println("=== TESTE DA CALCULADORA IMC ===\n");
        
        // Teste 1: Caso normal
        try {
            System.out.println("Teste 1: Peso 70kg, Altura 1.75m");
            ImcResponse response = imcService.calcularImc(70, 1.75);
            System.out.println("IMC: " + String.format("%.2f", response.getImc()));
            
            ImcClassificacaoResponse classificacao = imcService.calcularImcComClassificacao(70, 1.75);
            System.out.println("Classificação: " + classificacao.getClassificacao());
            System.out.println("Sugestão: " + classificacao.getSugestao());
            System.out.println("✓ PASSOU\n");
        } catch (Exception e) {
            System.out.println("✗ FALHOU: " + e.getMessage() + "\n");
        }
        
        // Teste 2: Peso inválido (negativo)
        try {
            System.out.println("Teste 2: Peso inválido (-10kg)");
            imcService.calcularImc(-10, 1.75);
            System.out.println("✗ FALHOU: Deveria ter lançado exceção\n");
        } catch (InvalidWeightException e) {
            System.out.println("✓ PASSOU: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("✗ FALHOU: Exceção incorreta - " + e.getMessage() + "\n");
        }
        
        // Teste 3: Altura inválida (zero)
        try {
            System.out.println("Teste 3: Altura inválida (0m)");
            imcService.calcularImc(70, 0);
            System.out.println("✗ FALHOU: Deveria ter lançado exceção\n");
        } catch (DivisionByZeroLikeException e) {
            System.out.println("✓ PASSOU: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("✗ FALHOU: Exceção incorreta - " + e.getMessage() + "\n");
        }
        
        // Teste 4: Peso muito alto
        try {
            System.out.println("Teste 4: Peso muito alto (500kg)");
            imcService.calcularImc(500, 1.75);
            System.out.println("✗ FALHOU: Deveria ter lançado exceção\n");
        } catch (InvalidWeightException e) {
            System.out.println("✓ PASSOU: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("✗ FALHOU: Exceção incorreta - " + e.getMessage() + "\n");
        }
        
        // Teste 5: Altura muito baixa
        try {
            System.out.println("Teste 5: Altura muito baixa (0.3m)");
            imcService.calcularImc(70, 0.3);
            System.out.println("✗ FALHOU: Deveria ter lançado exceção\n");
        } catch (InvalidHeightException e) {
            System.out.println("✓ PASSOU: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("✗ FALHOU: Exceção incorreta - " + e.getMessage() + "\n");
        }
        
        System.out.println("=== TESTES CONCLUIDOS ===");
    }
}