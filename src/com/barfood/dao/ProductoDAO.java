package com.barfood.dao;

import com.barfood.model.Producto; 
import com.barfood.util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *Clase encargada de realizar opera ciones CRUD
 * 
 * @author JUANPABLOQUINTERO
 */
public class ProductoDAO {
    


/**
 * Inserta un producto en la base de datos
 * 
 * @param producto objeto Producto a registrar.
 */

public void insertar(Producto producto) {
    
    String sql = "INSERT INTO producto(nombre, descripcion, precio, stock, id_categoria, id_proveedor) VALUES (?, ?, ?, ?, ?, ?)";
    
    try (
        
        Connection conexion = Conexion.conectar();
        
            
    ) {
        
        System.out.println(sql);
        
        
        PreparedStatement ps = conexion.prepareStatement(sql);
        
        
        ps.setString(1, producto.getNombre());
        ps.setString(2, producto.getDescripcion());
        ps.setDouble(3, producto.getPrecio());
        ps.setInt(4, producto.getStock());
        ps.setInt(5, producto.getIdCategoria());
        ps.setInt(6, producto.getIdProveedor());
        
        ps.executeUpdate();
        
        System.out.println("Producto registrado correctamente.");
        
      } catch (SQLException e) {
          
          System.out.println("Error al insertar producto: " + e.getMessage());
      }
}

    /**
     * Muestra todos los productos registrados 
     * 
     */
    
    public void listar() {
        
        String sql = "SELECT * FROM producto";
        
        try (
             
              Connection conexion = Conexion.conectar();
              PreparedStatement ps = conexion.prepareStatement(sql);
              ResultSet rs = ps.executeQuery()
                
                
                
        ) {
            
          while (rs.next()) {
              
              System.out.println(
                     rs.getInt("id_producto") + " - "
                    + rs.getString("nombre") + " - "  
                    + rs.getString("descripcion") + " - "
                    + rs.getDouble("precio") + " - "
                    + rs.getInt("stock") + " - "
                    + rs.getInt("id_categoria") + " - "  
                    + rs.getInt("id_proveedor")
                      
              );
          } 
          
        } catch (SQLException e) {
            
            System.out.println("Error al consultar productos: " + e.getMessage());
        }
    }
    
    /**
     * Actualiza los datos de un producto
     * 
     * @param producto producto con la informaciòn actualizada
     */
    
    public void actualizar(Producto producto) {
        
        String sql = "UPDATE producto SET "
                + "nombre = ?, "
                + "descripcion = ?, "
                + "precio = ?, "
                + "stock = ?, "
                + "id_categoria = ?, "
                + "id_proveedor = ? "
                + "WHERE id_producto = ? ";
        
        try (
                
              Connection conexion = Conexion.conectar();
              PreparedStatement ps = conexion.prepareStatement(sql);
                
           ) {
            
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getIdCategoria());
            ps.setInt(6, producto.getIdProveedor());
            ps.setInt(7, producto.getId());
            
            ps.executeUpdate();
            
            System.out.println("Producto actualizado correctamente. ");
            
            
        } catch (SQLException e) {
            
            System.out.println("Error al actualizar producto:" + e.getMessage());
        }
    }
    
    /**
     * Elimina un producto de la base de datos
     * 
     * @param id identìficador del producto a eliminar
     */
    
    public void eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        
        try (
                
            Connection conexion = Conexion.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
                
        ) {
            
            ps.setInt(1, id);
            
            ps.executeUpdate();
            
            System.out.println("Producto eliminado correctamente. ");
            
        } catch (SQLException e) {
            
            System.out.println("Error al eliminar producto: " + e.getMessage());
        }
        
    }
    
}

      


