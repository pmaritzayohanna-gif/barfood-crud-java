
package com.barfood.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



/**
 *Clase encargada de establecer la conexión con la base de datos BARFOOD
 * 
 * @author JUANPABLOQUINTERO
 */
public class Conexion {
    
    /**
     * URL de conexión a la base de datos.
     */
    
    private static final String URL =
             "jdbc:mysql://localhost:3307/barfood";
    
    /**
     * Usuario de la base de datos
     */
    
    private static final String USER = "root";
    
    /**
     * Contraseña de la base de datos
     */
    
    
    private static final String PASSWORD = "1234";
    
    /**
     * Establece y devuelve una conexión a la base de datos
     * 
     * @return objeto Connection
     */
    
    public static Connection conectar() {
        
        Connection conexion = null;
        
        try {
            
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            
            System.out.println("Conexión exitosa a BARFOOD");
            
        
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        
        return conexion;
    }
}
