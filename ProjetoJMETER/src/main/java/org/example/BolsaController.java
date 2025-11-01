package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BolsaController {

    @GetMapping("/bolsa")
    public double calcular(
            @RequestParam double rendaMensal,
            @RequestParam double nota,
            @RequestParam String curso) {

        OportunidadeEstudo oportunidade = new OportunidadeEstudo();
        return oportunidade.calcularBolsa(rendaMensal, nota, curso);
    }
}
