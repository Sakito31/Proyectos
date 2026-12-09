package com.example.proyecto_pizzeria.models;

public class Pedido {

    private int id;
    private String cliente;
    private String pizza;
    private String fecha;
    private int cantidad;
    private double precio;
    private double importe;
    private String estado;

    // GETTER
    public int getId() { return id; }
    public double getPrecio() { return precio; }
    public double getImporte() { return importe; }
    public String getCliente() { return cliente; }
    public String getPizza() { return pizza; }
    public String getFecha() { return fecha; }
    public int getCantidad() { return cantidad; }
    public String getEstado() { return estado; }

    // SETTER
    public void setId(int id) { this.id = id; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public void setPizza(String pizza) { this.pizza = pizza; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setImporte(double importe) { this.importe = importe; }
    public void setEstado(String estado) { this.estado = estado; }
}