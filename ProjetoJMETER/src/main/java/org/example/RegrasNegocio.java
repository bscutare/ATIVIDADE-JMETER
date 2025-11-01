package org.example;

public class RegrasNegocio {
    private double nota;
    private double rendaMensal;
    private String curso;

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }


    public double getRendaMensal() {
        return rendaMensal;
    }

    public void setRendaMensal(double rendaMensal) {
        this.rendaMensal = rendaMensal;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public RegrasNegocio() {
    }

    public RegrasNegocio(double nota, double rendaMensal,String curso) {
        this.nota = nota;
        this.rendaMensal = rendaMensal;
        this.curso = curso;
    }
}
