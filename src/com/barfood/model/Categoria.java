
package com.barfood.model;

/**
 *Clase que representa una categorìa de productos en la tienda BARFOOD
 * Permite clasificar los productos segùn su tipo.
 * @author JUANPABLOQUINTERO
 */
public class Categoria {
    
    private int id;
    private String nombre;
    private String descripcion;
    
/**
 * Constructor vacìo
 */ 
    
  public Categoria() {
      
  } 
  
  /**
   * Constructor con parametros
   * 
   * @param id identìficador de la categorìa
   * @param nombre Nombre de la categorìa
   * @param descripcion Descriciòn de la categorìa
   */
  
  public Categoria(int id, String nombre, String descripcion) {
      this.id = id;
      this.nombre = nombre;
      this.descripcion = descripcion;
  }
  
  /**
   * Obtiene el identìficador de la categorìa.
   * @return id de la categorìa.
   */
  
  public int getId() {
      return id;
  }
  
  /**
   * Establece el identìficador de la categorìa.
   * @param id identìficador de la categorìa.
   */
    
  public void setId(int id) {
      this.id = id;
      
  }
  
  /** 
   * Obtiene el nombre de la categorìa.
   * @return nombre de la categorìa.
   */
  
  public String getNombre() {
      return nombre;
  } 
  
  /**
   * Establece el nombre de la categorìa.
   * @param nombre nombre de la categorìa.
   */
  
  public void setNombre(String nombre) {
      this.nombre = nombre;
      
  }
  
  /**
   * Obtiene la deccripciòn de la categorìa.
   * @return descriciòn de la categorìa.
   */
  
  public String getDescripcion() {
      return descripcion;
  }
  
  /**
   * Establece la descripciòn de la categorìa.
   * @param descripcion descripciòn de la categorìa.
   */
  
  public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
      
  }
  
  
}
