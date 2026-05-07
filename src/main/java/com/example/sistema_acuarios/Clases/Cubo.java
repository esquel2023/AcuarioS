package com.example.sistema_acuarios.Clases;

public class Cubo extends Acuario {

    private Double numero;

    public Cubo(double numero) {

        this.numero = numero;

    }
    //Implemento los metodos Heredados de la Class_Acuario
    @Override
    public double calcularArea() {

        return 6 * (numero*numero);
    }

    @Override
    public double calcularVolumen() {
    volumenTotal=numero*numero*numero;
        return volumenTotal;
    }


}
