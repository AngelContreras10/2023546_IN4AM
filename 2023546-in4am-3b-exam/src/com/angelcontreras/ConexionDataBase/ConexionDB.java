/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.angelcontreras.ConexionDataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author angel
 */

public class ConexionDB {

    private static   String URL = "jdbc:mysql://localhost:3306/exam_b3_in4am";
    private static  String USER = "IN4AM";
    private  static String PASSWORD = "@dmin4AM";
    private final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
  

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}