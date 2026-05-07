package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.Clases.*;
import com.example.sistema_acuarios.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;


public class AgregarAdornoController {

    public TextField agregarAdornoVolumen;
    @FXML
    Label text;
    Acuario acuario;

    Validar validar = new Validar();

    GestorAdornos gestorAdornos;

    public void setAcuario(Acuario acuario) {
        this.acuario = acuario;
    }

    public void OnAgregarAgregarAdornoActionButtonClick(ActionEvent actionEvent) throws IOException {


        validar.setNumero(String.valueOf(agregarAdornoVolumen.getText()));
        boolean datos = validar.validarDatos();

        if(validar.validarDatos()){

            Adorno adorno = new Adorno(Double.parseDouble(agregarAdornoVolumen.getText()));
            acuario.agregarAdorno(adorno);

            gestorAdornos = new GestorAdornos(acuario);
            gestorAdornos.agregarAdorno(adorno);
            gestorAdornos.agregarAdorno(adorno);
            ///CuboVolumenOcupado.setText(String.valueOf(cubo.calcularVolumenOcupado()));
          //  CuboVolumenDisponible.setText(String.valueOf(cubo.calcularVolumenDisponible()));
            //CuboLitrosDisponibles.setText(String.valueOf(cubo.calcularLitrosDisponibles()));
        }

        // 1. Cargar el FXML
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Cubo.fxml"));
        Parent root = loader.load();
        // 2. Obtener la instancia del segundo controlador
        CuboController p3Controller = loader.getController();
        // 3. Pasar el dato usando el método que creamos
        p3Controller.mostrarDatosAdornos(gestorAdornos);
        // 4. Cambiar la escena
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
        //  Stage stageA = (Stage) (AgregarPezComida.getScene().getWindow());
        //  stageA.close();
        // stage.close();

        //text.getScene().getWindow().hide();
        
    }
}
