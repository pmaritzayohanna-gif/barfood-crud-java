
package com.barfood.model;

/**
 *Clase que representa un cliente de la tienda BARFOOD.
 * Almacena la informacion basica de los clientes.
 * @author JUANPABLOQUINTERO.
 */
public class Cliente {
  
    private int id;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;
    
    /**
     * Constructor vacío
     */
    
    public Cliente() {
        
    }
    
    /**
     * Constructor con parámetros.
     * 
     * @param id Identificador del cliente.
     * @param nombre Nombre del cliente
     * @param apellido Apellido del cliente
     * @param correo Correo del cliente
     * @param telefono Teléfono del cliente
     */
    
    public  Cliente(int id, String nombre, String apellido, String correo, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
    }
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    /** 
     * Obtiene el nombre del cliente
     * @return nombre del cliente
     */
    
    public String getNombre() {
        return nombre;
}
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getCorreo() {
        return correo;
    }
    
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
