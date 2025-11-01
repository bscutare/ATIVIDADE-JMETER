package org.example;

import java.util.Objects;

public class OportunidadeEstudo {

    public double calcularBolsa(double rendaMensal, double nota, String curso){
        int valorBolsa = 0;

        if(nota >= 9){
            valorBolsa = 70;
        }else if(nota >= 8){
            valorBolsa = 50;
        }else if(nota >= 7){
            valorBolsa = 30;
        }

        if(rendaMensal < 2000){
            valorBolsa += 20;
        }else if(rendaMensal < 4000){
            valorBolsa += 10;
        }

        if(Objects.equals(curso, "pos")){
            valorBolsa -= 10;
        }else if(Objects.equals(curso, "graduacao")){
            valorBolsa -= 10;
        }else if(Objects.equals(curso, "tecnico")){
            valorBolsa += 5;
        }

        if(valorBolsa > 100){
            valorBolsa = 100;
        }else if(valorBolsa < 0){
            valorBolsa = 0;
        }

        return valorBolsa;
    }
}
