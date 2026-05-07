package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class HelloController {
    @FXML
    Label text;


    public void OnCuboActionButtonClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Cubo.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("ACUARIO");
        stage.setScene(scene);
        stage.show();
       // text.getScene().getWindow().hide();



    }
    
    @FXML
    void  OnRectanguloActionButtonClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Rectangular.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        Stage stage = new Stage();
        stage.setTitle("ACUARIO");
        stage.setScene(scene);
        stage.show();
        text.getScene().getWindow().hide();
    }

    public void OnPiramideActionButtonClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Piramide.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        Stage stage = new Stage();
        stage.setTitle("ACUARIO");
        stage.setScene(scene);
        stage.show();
        text.getScene().getWindow().hide();
    }

    public void OnEsferaActionButtonClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Esfera.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("ACUARIO");
        stage.setScene(scene);
        stage.show();
        text.getScene().getWindow().hide();
    }
}
