package com.example.sistema_acuarios.Clases;

public class Rectangulo extends Acuario{

    private Double largo;
    private Double ancho;
    private Double alto;

    public Rectangulo(Double numero, Double numeroB, Double numeroC) {
        this.largo = numero;
        ancho = numeroB;
        alto = numeroC;
    }

    //Implemento los metodos Heredados de la Class_Acuario
    @Override
    public double calcularArea() {

        return (2*(largo * ancho + largo * alto + ancho * alto));
    }

    @Override
    public double calcularVolumen() {

        return largo*ancho*alto;
    }

}
