package br.seuNome.CalculadoraIMC;

import org.springframework.stereotype.Service;

@Service
public class ImcService {

    public ImcResponse calcularImc(double peso, double altura) {
        ImcValidator.validarPeso(peso);
        ImcValidator.validarAltura(altura);

        double imc = peso / (altura * altura);
        return new ImcResponse(imc);
    }

    public ImcClassificacaoResponse calcularImcComClassificacao(double peso, double altura) {
        ImcResponse imcResponse = calcularImc(peso, altura);
        double imc = imcResponse.getImc();

        String classificacao;
        String sugestao;

        if (imc < 18.5) {
            classificacao = "Baixo peso";
            sugestao = "Consulte um nutricionista para ganhar peso de forma saudável.";
        } else if (imc < 25) {
            classificacao = "Peso normal";
            sugestao = "Mantenha um estilo de vida saudável com dieta equilibrada e exercícios.";
        } else if (imc < 30) {
            classificacao = "Sobrepeso";
            sugestao = "Considere reduzir calorias e aumentar a atividade física.";
        } else if (imc < 35) {
            classificacao = "Obesidade grau 1";
            sugestao = "Procure orientação médica para perda de peso gradual.";
        } else if (imc < 40) {
            classificacao = "Obesidade grau 2";
            sugestao = "Busque acompanhamento profissional para controle de peso.";
        } else {
            classificacao = "Obesidade grau 3";
            sugestao = "Consulte um especialista imediatamente para tratamento intensivo.";
        }

        return new ImcClassificacaoResponse(imc, classificacao, sugestao);
    }
}