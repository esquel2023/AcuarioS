package com.example.sistema_acuarios.Controladores;

import com.example.sistema_acuarios.Clases.*;
import com.example.sistema_acuarios.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class CuboController {


    @FXML
     Label text;
    @FXML
    private TextField TaCubo ;
    @FXML
    private TextField CuboPezVolumen;
    @FXML
    private TextField CuboPezComida;
    @FXML
    private Label AreaCubo;
    @FXML
    private Label VolumenCubo;
    @FXML
    private Label LitrosCubo;
    @FXML
    private Label CuboTotalComida;
    @FXML
    private Label CuboVolumenOcupado;
    @FXML
    private Label CuboVolumenDisponible;
    @FXML
    private Label CuboLitrosDisponibles;
    @FXML
    private TextField CuboAdornoVolumen;
    @FXML
    private Button BT_CuboMenuPrincipal;

    Acuario cubo;

    Validar validar = new Validar();


    //Metodo del cuboTotalComida
    public void setCuboTotalComida(Label cuboTotalComida) {
        CuboTotalComida = cuboTotalComida;
    }



    public void OnAceptarCuboActionButtonClick(ActionEvent actionEvent) throws IOException {
      //Llama a la Clase Validar donde verifica que el Dato que se ingreso no sea texto
        validar.setNumero(TaCubo.getText());

        if(validar.validarDatos()){
            cubo = new Cubo(Double.parseDouble(TaCubo.getText()));
            mostrarCubo();
        }
    }
    public void mostrarDatos(GestorPeces gestorPeces){
        CuboTotalComida.setText(String.valueOf(gestorPeces.calcularComidaTotal()));
        CuboVolumenOcupado.setText(String.valueOf(gestorPeces.calcularVolumenOcupado()));
        CuboVolumenDisponible.setText(String.valueOf(gestorPeces.calcularVolumenDisponible()));
        CuboLitrosDisponibles.setText(String.valueOf(gestorPeces.calcularLitrosDisponibles()));
        this.cubo=gestorPeces.getAcuario();
        mostrarCubo();
    }
    public void mostrarCubo(){
        AreaCubo.setText(String.valueOf(cubo.calcularArea()));
        VolumenCubo.setText(String.valueOf(cubo.calcularVolumen()));
        LitrosCubo.setText(String.valueOf(cubo.calcularLitrosTotal()));
    }

    public void mostrarDatosAdornos(GestorAdornos gestorAdornos){
        CuboVolumenOcupado.setText(String.valueOf(gestorAdornos.calcularVolumenOcupado()));
        CuboVolumenDisponible.setText(String.valueOf(gestorAdornos.calcularVolumenOcupado()));
      //  CuboLitrosDisponibles.setText(String.valueOf(gestorAdornos.c.calcularLitrosDisponibles()));
        this.cubo=gestorAdornos.getAcuario();
        mostrarCubo();
    }

    public void OnMenuPrincipalCuboActionButtonClick(ActionEvent actionEvent) throws IOException {
        Stage stageA = (Stage) (VolumenCubo.getScene().getWindow());
        stageA.close();


    }

    public void OnAgregarPezCuboActionButtonClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Agregar_Pez.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        AgregarPezController controller = loader.getController();
        controller.setAcuario(cubo);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
        Stage stageA = (Stage) (text.getScene().getWindow());
        stageA.close();
    }

    public void OnAgregarAdornoCuboActionButtonClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Pantalla_Agregar_Adorno.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        AgregarAdornoController controller = loader.getController();
        controller.setAcuario(cubo);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
        Stage stageA = (Stage) (text.getScene().getWindow());
        stageA.close();
    }


}
