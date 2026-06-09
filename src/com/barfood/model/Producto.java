
package com.barfood.model;

/**
 *Clase que representa un producto de la tienda BARFOOD.
 * Almacena la informacion basica de los productos disponibles
 * @author JUANPABLOQUINTERO
 */

public class Producto {
    
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private String descripcion;
    private int idCategoria;
    private int idProveedor;
    
    /**
     * Costructor vacío.
     */
    
    public Producto () {
        
    }
    
    /** 
     * Construtor con parametros.
     * 
     * @param id identificador del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param stock Cantidad disponible
     */
    
    public Producto(int id, String nombre, String descripcion, double precio, int stock, int idCategoria, int idProveedor) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.idCategoria = idCategoria;
        this.idProveedor = idProveedor;
    }
    
    /** 
     * Obtiene el identificador del producto
     * @return id del producto
     */
    
    public int getId() {
        return id;
    }
    
    /**
     * Establece el identificador del producto
     * @param id identificador del producto
     */
    
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Obtiene el nombre del producto
     * @return nombre del producto.
     */
    
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre del producto.
     * @param nombre nombre del producto
     */
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene el precio del precio
     * @return precio del producto
     */
    
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Etsablece el precio del producto.
     * @param precio precio del producto.
     */
    
    public void setPrecio(double precio) {
        this.precio = precio;
        
    }
    
    /**
     * Obtiene la cantidad disponible en inventario
     * @return stock disponible.
     */
    
    public int getStock() {
        return stock;
    }
    
    /**
     * Estable la cantidad disponible en inventario.
     * @param stock cantidad disponible.
     */
    
    public void setStock(int stock) {
        this.stock = stock;
        
    }
    
    /**
     * Obtiene la descripciòn del producto
     * @return descripciòn del producto.
     */
    
    public String getDescripcion() {
        return descripcion;
    }
    
    /**
     * Establece la descriciòn del producto
     * @param descripcion descripciòn del producto
     */
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    /**
     * Obtiene el identìficador de la categorìa
     * @return identìficador de la categorìa
     */
    
    public int getIdCategoria() {
        return idCategoria;
    }
    
    /**
     * Estable el identìficador de la categorìa
     * @param idCategoria identìficador de la categorìa
     */
    
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }
    
    /**
     * Obtiene el identìficador del proveedor
     * @return identìficador del proveedor
     */
    
    public int getIdProveedor() {
        return idProveedor;
    }
    
    /**
     * Establece el identìficador del proveedor
     * @param idProveedor identìficador del proveedor
     */
    
    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }
 }

    
