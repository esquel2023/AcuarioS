module com.example.sistema_acuarios {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;


    opens com.example.sistema_acuarios to javafx.fxml;
    exports com.example.sistema_acuarios;
    exports com.example.sistema_acuarios.Controladores;
    opens com.example.sistema_acuarios.Controladores to javafx.fxml;
}