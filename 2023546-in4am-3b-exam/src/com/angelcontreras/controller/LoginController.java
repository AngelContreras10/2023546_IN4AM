/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angelcontreras.controller;

import com.angelcontreras.ConexionDataBase.UsuarioConexionDB;
import com.angelcontreras.view.LoginView;
import com.angelcontreras.view.RegistroView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.sql.SQLException;
/**
 *
 * @author angel
 */
public class LoginController {
    private  LoginView view;
    private  UsuarioConexionDB usuarioDAO;
    private  Stage stage;

    public LoginController(LoginView view, Stage stage) {
        this.view = view;
        this.stage = stage;
        this.usuarioDAO = new UsuarioConexionDB();
        initEvents();
    }

    private void initEvents() {
        // Evento al presionar "Ingresar"
        view.getBtnLogin().setOnAction(e -> procesarLogin());

        // Evento para navegar hacia la vista de Registro
        view.getBtnIrRegistro().setOnAction(e -> abrirRegistro());
    }

    private void procesarLogin() {
        String username = view.getUsername();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos Incompletos", "Ingrese usuario y contraseña.");
            return;
        }

        try {
            // Consulta en la base de datos MySQL real mediante JDBC
            boolean valido = usuarioDAO.validarLogin(username, password);

            if (valido) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Bienvenido", "¡Inicio de sesión exitoso!");
                // Aquí podrías cargar la ventana Principal del sistema
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Acceso Denegado", "Usuario o contraseña incorrectos.");
            }

        } catch (SQLException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "Error al consultar la base de datos: " + ex.getMessage());
        }
    }

    private void abrirRegistro() {
        RegistroView registroView = new RegistroView();
        new RegistroController(registroView, stage);
        stage.getScene().setRoot(registroView.getRoot());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
