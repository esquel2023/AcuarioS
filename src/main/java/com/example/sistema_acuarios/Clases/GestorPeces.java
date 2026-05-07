package com.example.sistema_acuarios.Clases;


public class GestorPeces {


  Acuario acuario;


    public GestorPeces(Acuario acuario) {
        this.acuario = acuario;
    }

    boolean puedeAgregarPez(Pez pez) {
        double volumenDisponible = calcularVolumenDisponible();
        return (volumenDisponible - pez.volumen) > 0;
    }

    public double calcularVolumenDisponible() {
        return acuario.calcularVolumen() - calcularVolumenOcupado();
    }
    
    public void agregarPez(Pez pez) {
        if (puedeAgregarPez(pez)) {
            acuario.setPeces(pez);
        } else {
            System.out.println("No se puede agregar el pez: el acuario se quedaría sin agua.");
        }
    }

    public double calcularVolumenOcupado(){
        double total = 0;
        for (Pez p : acuario.getPeces()) {
            total += p.volumen;
        }
        return total;
    }

    public double calcularComidaTotal() {
        double total = 0;
        for (Pez p : acuario.getPeces()) {
            total += p.comidaDiaria;
        }
        return total;
    }

    //Calcula Litros Totales
    public double calcularLitrosTotal() {
        return acuario.calcularVolumen() * 1000;
    }

    //Calcula Litros Reales
    public double calcularLitrosReales() {
        return calcularLitrosTotal() * 0.9;
    }

    // Calcula Litros Ocupados
    public double calcularLitrosOcupados() {
        return calcularVolumenOcupado() * 1000;
    }

    //Calcula Litros Disponibles
    public double calcularLitrosDisponibles() {
        return  calcularLitrosReales()- calcularLitrosOcupados();
    }


    public Acuario getAcuario() {
        return acuario;
    }
}
