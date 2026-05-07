package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.Clases.Acuario;
import com.example.sistema_acuarios.Clases.GestorPeces;
import com.example.sistema_acuarios.Clases.Pez;
import com.example.sistema_acuarios.Clases.Validar;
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
import java.util.Objects;


public class AgregarPezController {

    public TextField agregarPezVolumen;
    public TextField AgregarPezComida;
    @FXML
    Label text;

    Acuario acuario;

    Validar validar = new Validar();

    GestorPeces gestorPeces;
    //
    public void setAcuario(Acuario acuario) {
        this.acuario = acuario;
        System.out.println(acuario.calcularVolumen());
        System.out.println("OKEEEY");
    }

    public void OnAgregarPezActionButtonClick(ActionEvent actionEvent) throws IOException {
        validar.setNumero(String.valueOf(agregarPezVolumen.getText()));
        boolean datos = validar.validarDatos();
        validar.setNumero(String.valueOf(AgregarPezComida.getText()));
        boolean datos2 = validar.validarDatos();
        if(datos && datos2){
            Pez pez = new Pez((Double.parseDouble(agregarPezVolumen.getText())),(Double.parseDouble(AgregarPezComida.getText())));
            gestorPeces = new GestorPeces(acuario);
            gestorPeces.agregarPez(pez);
            gestorPeces.calcularComidaTotal();
        }

        // 1. Cargar el FXML
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Cubo.fxml"));
        Parent root = loader.load();
        // 2. Obtener la instancia del segundo controlador
        CuboController p2Controller = loader.getController();
        // 3. Pasar el dato usando el método que creamos
        p2Controller.mostrarDatos(gestorPeces);
        // 4. Cambiar la escena
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
      //  Stage stageA = (Stage) (AgregarPezComida.getScene().getWindow());
      //  stageA.close();
       // stage.close();

    }


}

