/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angelcontreras.controller;

import com.angelcontreras.model.Usuarios;
import com.angelcontreras.ConexionDataBase.UsuarioConexionDB;
import com.angelcontreras.view.LoginView;
import com.angelcontreras.view.RegistroView;
import javafx.scene.control.Alert;

import java.sql.SQLException;
import javafx.stage.Stage;
/**
 *
 * @author angel
 */
public class RegistroController {
    private  RegistroView view;
    private  UsuarioConexionDB usuarioDAO;
    private  Stage stage;

    public RegistroController(RegistroView view, Stage stage) {
        this.view = view;
        this.stage = stage;
        this.usuarioDAO = new UsuarioConexionDB();
        initEvents();
    }

    private void initEvents() {
        view.getBtnRegistrar().setOnAction(e -> procesarRegistro());
        
        // Evento para volver al Login
        view.getBtnVolverLogin().setOnAction(e -> abrirLogin());
    }

    private void procesarRegistro() {
        String nombre = view.getNombreCompleto();
        String username = view.getUsername();
        String email = view.getEmail();
        String password = view.getPassword();
        String confirmPassword = view.getConfirmPassword();

        if (nombre.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos Incompletos", "Por favor complete todos los campos.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "Las contraseñas no coinciden.");
            return;
        }

        try {
            if (usuarioDAO.existeUsuarioOEmail(username, email)) {
                mostrarAlerta(Alert.AlertType.ERROR, "Usuario existente", "El nombre de usuario o correo ya está en uso.");
                return;
            }

            Usuarios nuevoUsuarios = new Usuarios(nombre, username, email, password);
            boolean exito = usuarioDAO.registrarUsuario(nuevoUsuarios);

            if (exito) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "¡Registro Exitoso!", "El usuario '" + username + "' ha sido creado correctamente.");
                abrirLogin(); // Regresa al login automáticamente tras registrarse
            }

        } catch (SQLException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "Error al guardar en la base de datos: " + ex.getMessage());
        }
    }

    private void abrirLogin() {
        LoginView loginView = new LoginView();
        new LoginController(loginView, stage);
        stage.getScene().setRoot(loginView.getRoot());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}