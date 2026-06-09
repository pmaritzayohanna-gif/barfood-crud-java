
package com.barfood.model;

/**
 *Clase que representa un proveedor de la tienda BARFOOD
 * Almacena la información básica de los proveedores
 * 
 * @author JUANPABLOQUINTERO
 */
public class Proveedor {
    
    private int id;
    private String nombre;
    private String telefono;
    private String direccion;
    
    /**
     * Constructor vacio.
     */
    
   public Proveedor() {
       
   }
   
   /**
    * Constructor con parámetros
    * 
    * @param Id identificador del Proveedor.
    * @param nombre Nombre del Proveedor.
    * @param telefono Teléfono del Proveedor.
    * @param direccion Dirección del Proveedor.
    */
   
   public Proveedor(int id, String nombre, String telefono, String direccion) {
       this.id = id;
       this.nombre = nombre;
       this.telefono = telefono;
       this.direccion = direccion;
   }
   
   /**
    * Obtiene el identifaicador del proveedor
    * @return id del proveedor
    */
   
   public int getId() {
       return id;
   }
   
   /**
    * Establece el identíficador del proveedor
    * @param id identifaicador del proveedor
    */
   
   public void setId(int id) {
       this.id = id;
   }
   
   /**
    * Obtiene el nombre del proveedor
    * @return nombre del proveedor.
    */
   
   public String getNombre() {
       return nombre;
   }
   
   
   /**
    * Estable el nombre del proveedor
    * @param nombre nombre del proveedor
    */
   public void setNombre(String nombre) {
       this.nombre = nombre;
   }
   
   /**
    * Obtiene el teléfono del proveedor 
    * @return teléfono del proveedor
    */
   
   public String getTelefono() {
       return telefono;
   }
   
   /**
    * Establece el teléfono del proveedor
    * @param telefono teléfono del proveedor
    */
   
   public void setTelefono(String telefono) {
       this.telefono = telefono;
   }
   
   /**
 * Obtiene la dirección del proveedor.
 * @return dirección del proveedor.
 */
   
   public String getDireccion() {
       return direccion;
   }
   
   /**
    * Establece la dirección del proveedor
    * @param direccion dirección del proveedor
    */
   
   public void setDireccion(String direccion) {
       this.direccion = direccion;
   }
}
