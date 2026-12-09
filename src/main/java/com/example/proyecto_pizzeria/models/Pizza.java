package com.example.proyecto_pizzeria.models;

public class Pizza {

    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private String imagen;
    private boolean activa;

    public Pizza() {
    }

    public Pizza(String nombre, double precio, String descripcion, String imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public String getImagen() { return imagen; }
    public boolean getActiva() { return activa; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    public void setActiva(boolean activa) { this.activa = activa; }
}