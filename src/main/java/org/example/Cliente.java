package org.example;

import java.util.ArrayList;

public class Cliente {
    private String dni;
    private String nombre;
    private String telefono;

    // MULTILISTA
    // Cada cliente puede tener varias ventas almacenadas en una lista.
    private ArrayList<Venta> ventas;

    public Cliente(String dni, String nombre, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.ventas = new ArrayList<>();
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    // Se agrega una nueva venta a la lista del cliente.
    public void agregarVenta(Venta venta) {
        ventas.add(venta);
    }

    @Override
    public String toString() {
        return "DNI: " + dni +
            " | Nombre: " + nombre +
                " | Telefono: " + telefono;

    }
}
