package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.Clases.Cubo;
import com.example.sistema_acuarios.Clases.Esfera;
import com.example.sistema_acuarios.Clases.Validar;
import com.example.sistema_acuarios.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import java.io.IOException;
import javafx.scene.control.Alert;
public class EsferaController {

    @FXML
    Label text;
    @FXML
    private TextField TA_PiEsfera ;
    @FXML
    private Label AreaEsfera;
    @FXML
    private Label VolumenEsfera;
    @FXML
    private Label LitrosEsfera;


    Validar validar = new Validar();

    public void OnAceptarPiramideActionButtonClick(ActionEvent actionEvent) {
        //Llama a la Clase Validar donde verifica que el Dato que se ingreso no sea texto
        validar.setNumero(TA_PiEsfera.getText());

        if (validar.validarDatos() ) {

            Esfera esfera = new Esfera(Double.parseDouble(TA_PiEsfera.getText()));

            AreaEsfera.setText(String.valueOf(esfera.calcularArea()));
            VolumenEsfera.setText(String.valueOf(esfera.calcularVolumen()));
            LitrosEsfera.setText(String.valueOf(esfera.calcularLitrosTotal()));
        }

    }
// Vuelve a la Pantallla Principal que es donde esta el MENU
    public void OnMenuPrincipalPiramideActionButtonClick(ActionEvent actionEvent) throws IOException {
     //   FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Principal_Acuario.fxml"));
      //  Scene scene = new Scene(fxmlLoader.load(), 640, 480);
     //   Stage stage = new Stage();
     //   stage.setTitle("ACUARIO");
     //   stage.setScene(scene);
     //   stage.show();
     //   text.getScene().getWindow().hide();
    }
}
