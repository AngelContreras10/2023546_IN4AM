/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angelcontreras.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

/**
 *
 * @author angel
 */
public class RegistroView {
    private VBox root;
    private TextField txtNombreCompleto;
    private TextField txtUsername;
    private TextField txtEmail;
    private PasswordField txtPassword;
    private PasswordField txtConfirmPassword;
    private Button btnRegistrar;
    private Button btnVolverLogin;

    public RegistroView() {
        crearInterfaz();
    }

    private void crearInterfaz() {
        root = new VBox(12);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2c3e50;");

        Label lblTitulo = new Label("Crear Cuenta");
        lblTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

        txtNombreCompleto = crearTextField("Nombre Completo");
        txtUsername = crearTextField("Nombre de Usuario");
        txtEmail = crearTextField("Correo Electrónico");
        txtPassword = crearPasswordField("Contraseña");
        txtConfirmPassword = crearPasswordField("Confirmar Contraseña");

        btnRegistrar = new Button("Registrar");
        btnRegistrar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-pref-width: 220px;");

        btnVolverLogin = new Button("¿Ya tienes cuenta? Inicia sesión aquí");
        btnVolverLogin.setStyle("-fx-background-color: transparent; -fx-text-fill: #ecf0f1; -fx-underline: true;");

        root.getChildren().addAll(
            lblTitulo, txtNombreCompleto, txtUsername, txtEmail, 
            txtPassword, txtConfirmPassword, btnRegistrar, btnVolverLogin
        );
    }

    private TextField crearTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setMaxWidth(250);
        return tf;
    }

    private PasswordField crearPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setMaxWidth(250);
        return pf;
    }

    // Getters para el controlador
    public Parent getRoot() { return root; }
    public String getNombreCompleto() { return txtNombreCompleto.getText().trim(); }
    public String getUsername() { return txtUsername.getText().trim(); }
    public String getEmail() { return txtEmail.getText().trim(); }
    public String getPassword() { return txtPassword.getText(); }
    public String getConfirmPassword() { return txtConfirmPassword.getText(); }
    public Button getBtnRegistrar() { return btnRegistrar; }
    public Button getBtnVolverLogin() { return btnVolverLogin; }
}
