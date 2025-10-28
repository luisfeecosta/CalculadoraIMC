package br.seuNome.CalculadoraIMC;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/imc")
public class ImcController {

    private final ImcService imcService;
    
    public ImcController(ImcService imcService) {
        this.imcService = imcService;
    }

    @GetMapping
    public ImcResponse calcularImc(@RequestParam double peso, @RequestParam double altura) {
        return imcService.calcularImc(peso, altura);
    }

    @GetMapping("/classificacao")
    public ImcClassificacaoResponse calcularImcComClassificacao(@RequestParam double peso, @RequestParam double altura) {
        return imcService.calcularImcComClassificacao(peso, altura);
    }
}