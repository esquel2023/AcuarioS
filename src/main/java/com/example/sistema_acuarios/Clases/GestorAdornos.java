package com.example.sistema_acuarios.Clases;

public class GestorAdornos {

    Acuario acuario;

    //Constructor
    public GestorAdornos(Acuario acuario) {
        this.acuario = acuario;
    }

    //Agregar Adorno
    boolean puedeAgregarAdorno(Adorno adorno) {

        return ( acuario.calcularLitrosDisponibles() - (adorno.Volumen * 1000)) > 0;
    }

    //Calcula Volumen Ocupado
    public double calcularVolumenOcupado(){
        double total = 0;
        for (Adorno a : acuario.adornos) {
            total += a.Volumen;
        }
        return total;
    }

    public void agregarAdorno(Adorno adorno) {
        if (puedeAgregarAdorno(adorno)){
            acuario.adornos.add(adorno);

        }else{
            System.out.println("No hay litros disponibles para el adorno.");
        }
    }


    public Acuario getAcuario() {
        return acuario;
    }
}
