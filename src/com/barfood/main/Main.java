package com.barfood.main;

import com.barfood.util.Conexion;
import com.barfood.dao.ProductoDAO;
import com.barfood.model.Producto;
import java.sql.Connection;


/**
 *Clase principal del sistema BARFOOD
 * 
 * @author JUANPABLOQUINTERO
 */
public class Main {
    
    public static void main(String[] args) {
        
        Connection conexion = Conexion.conectar();
        
        if (conexion != null) {
            System.out.println("Sistema BARFOOD conectado correctamente.");
            
            ProductoDAO dao = new ProductoDAO();
            
            
            Producto producto = new Producto(
            1,
            "Barf pollo premium",
            "Comida BARF premium de pollo",
            20000.0,
            60,
            1,
            1
            
            );   
            
          dao.actualizar(producto);
          
          dao.eliminar(12);
            
            
          dao.listar();
          
          
            
        } else {
            System.out.println("No fue posible conectarcon la base de datos.");
        }
        
                
                
    }
    
}
