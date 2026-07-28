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

public class LoginView {
    private VBox root;
    private TextField txtUsername;
    private PasswordField txtPassword;
    private Button btnLogin;
    private Button btnIrRegistro;

    public LoginView() {
        crearInterfaz();
    }

    private void crearInterfaz() {
        root = new VBox(12);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2c3e50;");

        Label lblTitulo = new Label("Iniciar Sesión");
        lblTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

        txtUsername = new TextField();
        txtUsername.setPromptText("Nombre de Usuario");
        txtUsername.setMaxWidth(250);

        txtPassword = new PasswordField();
        txtPassword.setPromptText("Contraseña");
        txtPassword.setMaxWidth(250);

        btnLogin = new Button("Ingresar");
        btnLogin.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-pref-width: 220px;");

        btnIrRegistro = new Button("¿No tienes cuenta? Regístrate aquí");
        btnIrRegistro.setStyle("-fx-background-color: transparent; -fx-text-fill: #ecf0f1; -fx-underline: true;");

        root.getChildren().addAll(lblTitulo, txtUsername, txtPassword, btnLogin, btnIrRegistro);
    }

    // Getters para el Controlador
    public Parent getRoot() { return root; }
    public String getUsername() { return txtUsername.getText().trim(); }
    public String getPassword() { return txtPassword.getText(); }
    public Button getBtnLogin() { return btnLogin; }
    public Button getBtnIrRegistro() { return btnIrRegistro; }
}

