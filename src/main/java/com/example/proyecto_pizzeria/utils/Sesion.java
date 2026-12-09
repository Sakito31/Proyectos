package com.example.proyecto_pizzeria.utils;

import com.example.proyecto_pizzeria.models.Cliente;

public class Sesion {

    private static Cliente clienteActual;

    public static void setClienteActual(Cliente cliente) {
        clienteActual = cliente;
    }

    public static Cliente getClienteActual() {
        return clienteActual;
    }

    public static void cerrarSesion() {
        clienteActual = null;
    }
}
