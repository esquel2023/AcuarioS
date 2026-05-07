package com.example.sistema_acuarios.Clases;

import java.util.ArrayList;
import java.util.List;

public abstract class Acuario {
    public abstract double calcularArea();
    public abstract double calcularVolumen();

    //=======  MODIFICACION PARA PEZ =======

    double volumenTotal;
    private List<Pez> peces;
    List<Adorno> adornos;

    public List<Pez> getPeces() {
        return peces;
    }

    public void setPeces(Pez pez) {
        this.peces.add(pez);
    }

    Acuario() {
        this.peces = new ArrayList<>();
        this.adornos = new ArrayList<>();
    }

    //Agregar Adorno
    boolean puedeAgregarAdorno(Adorno adorno) {
        return (calcularLitrosDisponibles() - (adorno.Volumen * 1000)) > 0;
    }



   public double calcularVolumenDisponible() {
        return volumenTotal - calcularVolumenOcupado();
    }


    //Calcula Litros Totales
    public double calcularLitrosTotal() {
        return volumenTotal * 1000;
    }
    //Calcula Litros Reales
    public double calcularLitrosReales() {
        return volumenTotal * 0.9; //calcularLitrosTotal() *0.9;
    }
    //Calcula Volumen Ocupado
    public double calcularVolumenOcupado(){
        double total = 0;
           for (Adorno a : adornos) {
            total += a.Volumen;
        }
        return total;
    }

    // Calcula Litros Ocupados
    public double calcularLitrosOcupados() {
        return calcularVolumenOcupado() * 1000;
    }
    //Calcula Litros Disponibles
    public double calcularLitrosDisponibles() {
        return  calcularLitrosReales()- calcularLitrosOcupados();
    }

    public void agregarAdorno(Adorno adorno) {
        if (puedeAgregarAdorno(adorno)){
            adornos.add(adorno);

        }else{
            System.out.println("No hay litros disponibles para el adorno.");
        }
    }
}



