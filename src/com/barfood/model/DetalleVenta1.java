
package com.barfood.model;

/**
 *Clase que representa el detalle de una venta en la tienda BARFOOD.
 * Almacena los productos vendidos en cada venta.
 * @author JUANPABLOQUINTERO
 */
public class DetalleVenta {
    
    private int id;
    private int idVenta;
    private int idProducto;
    private int cantidad;
    private double subtotal;
    
 /**
  * Constructor vacìo
  */   
  
 public DetalleVenta() {
     
 }
 
 /**
  * Costructor con paràmetros.
  * 
  * @param id identificador del detatelle de venta
  * @param idVenta identificador de la venta
  * @param idProducto identìficador del producto.
  * @param cantidad cantidad de productos vendidos
  * @param subtotal subtotal de la venta.
  */
    
 public DetalleVenta(int id, int idVenta, int idProducto, int cantidad, double subtotal) {
     this.id = id;
     this.idVenta = idVenta;
     this.idProducto = idProducto;
     this.cantidad = cantidad;
     this.subtotal = subtotal;
 }
 
 /**
  * Obtiene el identìficador del detalle de venta.
  * @return id del detalle de venta.
  */
 
 public int getId() {
     return id;
 }
 
 /**
  * Establece el identìficador del detalle de venta.
  * @param id identìficador del detalle de venta.
  */
 
 public void setId(int id) {
     this.id = id;
 }
 
 /**
  * Obtiene el identìficador de la venta
  * @return identìficador de la venta
  */
 
 public int getIdVenta() {
     return idVenta;
 }
 
 /**
  * Establece el identìficador de la venta 
  * @param idVenta identìficador de la venta
  */
 
 public void setIdVenta(int idVenta) {
     this.idVenta = idVenta;
 }
 
 /**
  * Obtiene el identficador del producto
  * @return identìficador del producto 
  */
 public int getIdProducto() {
     return idProducto;
 }
 
 /**
  * Establece el identìficador del producto
  * @param idProducto identìficador del producto
  */
 
 public void setIdProducto(int idProducto) {
     this.idProducto = idProducto;
 }
 
 /**
  * Obtiene la cantidad de productos vendidos
  * @return cantidad de productos
  */
 
 public int getCantidad() {
     return cantidad;
 }
 
 /**
  * Establece la cantidad de productos vendidos
  * @param cantidad cantidad de productos
  */
 
 public void setCantidad(int cantidad) {
     this.cantidad = cantidad;
 }
 
 /**
  * Obtiene el subtotal de la venta
  * @return subtotal de la venta
  */
 
 public double getSubtotal() {
     return subtotal;
 }
 
 /**
  * Establece el subtotal de la venta
  * @param subtotal subtotal de la venta
  */
 
 public void setSubtotal(double subtotal) {
     this.subtotal = subtotal;
 }
 
}
