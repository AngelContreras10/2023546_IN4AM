/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angelcontreras.model;

/**
 *
 * @author angel
 */
public class Usuarios {

    private int id_usuarios;
    private String nombreCompleto;
    private String username;
    private String email;
    private String password;

    public Usuarios() {

    }

    public Usuarios(String nombreCompleto, String username, String email, String password) {
        this.nombreCompleto = nombreCompleto;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id_usuarios;
    }

    public void setId(int id) {
        this.id_usuarios = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
