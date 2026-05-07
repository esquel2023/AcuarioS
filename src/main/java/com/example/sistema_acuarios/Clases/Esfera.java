package com.example.sistema_acuarios.Clases;

public class Esfera extends Acuario {

    private Double numero;

    public Esfera(Double numero) {
        this.numero = numero;
    }

    //Implemento los metodos Heredados de la Class_Acuario
    @Override
    public double calcularArea() {
        return (4 *(Math.PI * (numero * numero)));
    }

    @Override
    public double calcularVolumen() {
        return (4/3) * Math.PI * (numero * numero * numero);
    }

}
