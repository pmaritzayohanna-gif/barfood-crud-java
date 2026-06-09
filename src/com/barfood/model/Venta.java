
package com.barfood.model;

/**
 *Clase que representa una venta realizada en la tienda BARFOOD.
 * Almacena la informaciòn general de una venta.
 * @author JUANPABLOQUINTERO
 */
public class Venta {
    
    private int id;
    private String fecha;
    private double total;
    private int idCliente;
    
    /**
     * Contructor vacìo
     * 
     */
    
   public Venta() {
       
   }
   
   /**
    * Constructor con paràmetros
    * 
    * @param id identìficador de la venta.
    * @param fecha fecha de la venta.
    * @param total total de la venta.
    * @param idCliente identìficador de la venta.
    */
   
   public Venta(int id, String fecha, double total, int idCliente) {
       this.id = id;
       this.fecha = fecha;
       this.total = total;
       this.idCliente = idCliente;
   }
   
   /**
    * Obtiene el identìficador de la venta 
    * @return id de la venta.
    */
   public int getId() {
       return id;
   }
   
   /**
    * Establece el identìficador de la venta.
    * @param id identìficador de la venta.
    */
   public void setId(int id) {
       this.id = id;
   }
   
   /**
    * Obtiene la fecha de la venta
    * @return fecha de la venta.
    */
   public String getFecha() {
       return fecha;
   }
   
   /**
    * Establece la fecha de la venta
    * @param fecha fecha de la venta.
    */
   public void setFecha(String fecha) {
       this.fecha = fecha;
   }
   
   /**
    * Obtiene el total de la venta.
    * @return total de la venta.
    */
   public double getTotal() {
       return total;
   }
   
   /**
    * Establece total de la venta.
    * @param total total de la venta. 
    */
   public void setTotal(double total) {
       this.total = total;
   }
   
   /**
    * Obtiene el identìficador del cliente
    * @return identìficador del cliente.
    */
   public int getIdCliente() {
       return idCliente;
   }
   
   /**
    * Establece el identìficador del cliente.
    * @param idCliente identìcador del cliente.
    */
   public void setIdCliente(int idCliente) {
       this.idCliente = idCliente;
   }
            
            
}
