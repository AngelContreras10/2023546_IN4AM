/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angelcontreras.ConexionDataBase;

import com.angelcontreras.ConexionDataBase.ConexionDB;
import com.angelcontreras.model.Usuarios;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author angel
 */
public class UsuarioConexionDB {

    public boolean registrarUsuario(Usuarios usuarios) throws SQLException {
        String sql = "INSERT INTO Usuarios (nombreCompleto, username, email, password) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, usuarios.getNombreCompleto());
            stmt.setString(2, usuarios.getUsername());
            stmt.setString(3, usuarios.getEmail());
            stmt.setString(4, usuarios.getPassword());

            return stmt.executeUpdate() > 0;
        }
    }

    // Validar login contra la base de datos real
    public boolean validarLogin(String username, String password) throws SQLException {
        String sql = "SELECT id_usuarios FROM usuarios WHERE username = ? AND password = ?";
        
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Validar si usuario o email ya existen
    public boolean existeUsuarioOEmail(String username, String email) throws SQLException {
        String sql = "SELECT id_usuarios FROM usuarios WHERE username = ? OR email = ?";
        
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, email);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }
}