package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.Clases.Rectangulo;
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

public class RectanguloController {

    @FXML
    Label text;
    @FXML
    private TextField TA_ladoRectangular;
    @FXML
    private TextField TA_anchoRectangular;
    @FXML
    private TextField TA_largoRectangular;
    @FXML
    private Label AreaRectangular;
    @FXML
    private Label VolumenRectangular;
    @FXML
    private Label LitrosRectangular;

    Validar validar = new Validar();



    public void OnMenuPrincipalPiramideActionButtonClick(ActionEvent actionEvent) throws IOException {
      //  FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Principal_Acuario.fxml"));
      //  Scene scene = new Scene(fxmlLoader.load(), 640, 480);
      //  Stage stage = new Stage();
      //  stage.setTitle("ACUARIO");
     //   stage.setScene(scene);
     //   stage.show();
     //   text.getScene().getWindow().hide();
    }

    public void OnAceptarRectangularActionButtonClick(ActionEvent actionEvent) {
        //Llama a la Clase Validar donde verifica que el Dato que se ingreso no sea texto
        validar.setNumero(TA_ladoRectangular.getText());
        boolean datos = validar.validarDatos();
        validar.setNumero(TA_anchoRectangular.getText());
        boolean datos2 = validar.validarDatos();
        validar.setNumero(TA_largoRectangular.getText());
        boolean datos3 = validar.validarDatos();

        if (datos && datos2 && datos3) {

            Rectangulo rectangulo = new Rectangulo(Double.parseDouble(TA_ladoRectangular.getText()),Double.parseDouble(TA_anchoRectangular.getText()),(Double.parseDouble(TA_largoRectangular.getText())));

            AreaRectangular.setText(String.valueOf(rectangulo.calcularArea()));
            VolumenRectangular.setText(String.valueOf(rectangulo.calcularVolumen()));
            LitrosRectangular.setText(String.valueOf(rectangulo.calcularLitrosTotal()));

        }

    }
}
