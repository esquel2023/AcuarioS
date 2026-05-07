package com.example.sistema_acuarios.Clases;

import javafx.scene.control.Alert;

public class Validar {

    private String numero;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Validar(String numero) {
        this.numero=numero;
    }
    public Validar() {
    }

    public boolean validarDatos() {
        return probarConvertir() && probarNegativo();
    }
    // Valida que no se ingrese un Numero Negativo
    boolean probarNegativo() {
        if (numero.contains("-") ) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Información");
            alert.setHeaderText("No se Ingresar un Numero NEGATIVO");
            alert.setContentText("No se Realizara la operacion.");
            alert.showAndWait();
        }
        return !numero.contains("-");
    }
    boolean probarConvertir(){
        try {
           Double.parseDouble(numero);
           return true;
        }catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error en el Formato");
            alert.showAndWait();
            return false;
        }
    }

}
