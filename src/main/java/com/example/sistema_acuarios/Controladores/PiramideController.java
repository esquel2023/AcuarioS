package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.Clases.Esfera;
import com.example.sistema_acuarios.Clases.Piramide;
import com.example.sistema_acuarios.Clases.Validar;
import com.example.sistema_acuarios.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class PiramideController {
    @FXML
    Label text;
    @FXML
    private TextField TA_ladoPiramide ;
    @FXML
    private TextField TA_lalturaPiramide ;
    @FXML
    private Label AreaPiramide;
    @FXML
    private Label VolumenPiramide;
    @FXML
    private Label LitrosPiramide;

    Validar validar = new Validar();


    public void OnAceptarPiramideActionButtonClick(ActionEvent actionEvent) {
        //Llama a la Clase Validar donde verifica que el Dato que se ingreso no sea texto
        validar.setNumero(TA_ladoPiramide.getText());
        boolean datos = validar.validarDatos();
        validar.setNumero(TA_lalturaPiramide.getText());
        boolean datos2 = validar.validarDatos();

        if ( datos && datos2 ) {

            Piramide piramide = new Piramide(Double.parseDouble(TA_ladoPiramide.getText()),Double.parseDouble(TA_lalturaPiramide.getText()));

            AreaPiramide.setText(String.valueOf(piramide.calcularArea()));
            VolumenPiramide.setText(String.valueOf(piramide.calcularVolumen()));
            LitrosPiramide.setText(String.valueOf(piramide.calcularLitrosTotal()));

        }

    }

    public void OnMenuPrincipalPiramideActionButtonClick(ActionEvent actionEvent) throws IOException {
      //  FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Principal_Acuario.fxml"));
      //  Scene scene = new Scene(fxmlLoader.load(), 640, 480);
     //   Stage stage = new Stage();
     //   stage.setTitle("ACUARIO");
     //   stage.setScene(scene);
      //  stage.show();
  //    //  text.getScene().getWindow().hide();
  }
}
