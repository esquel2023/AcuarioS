package com.example.sistema_acuarios.Clases;

public class Piramide extends Acuario {
    private Double numero;
    private Double numero_B;

    public Piramide(Double numero, Double numeroB) {
        this.numero = numero;
        numero_B = numeroB;
    }


    //Implemento los metodos Heredados de la Class_Acuario
    @Override
    public double calcularArea() {

        return ((numero_B * numero)/2) + (numero_B * numero);
    }

    @Override
    public double calcularVolumen()
    {
        return ((double) 1 /3 * (numero_B * numero_B));
    }

}
