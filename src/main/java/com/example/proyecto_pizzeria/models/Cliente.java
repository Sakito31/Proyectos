package com.example.proyecto_pizzeria.models;


/**
 * Entidad Cliente de nuestro sistema de BD.
 *
 */
public class Cliente {



    private int id;
    private String nombre;
    private String usuario;
    private String email;
    private String password;
    private String tipo;
    private boolean activo;
    private int totalPedidos;

    public Cliente() {
    }

    public Cliente(String nombre, String usuario, String email, String password) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.email = email;
        this.password = password;
    }

    //GETTERS
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getUsuario() {
        return usuario;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public String getTipo() {
        return tipo;
    }
    public boolean getActivo() {
        return activo;
    }
    public int getTotalPedidos() {return totalPedidos;}


    //SETTERS
    public void setId(int id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public void setTotalPedidos(int totalPedidos) {this.totalPedidos = totalPedidos;}






}