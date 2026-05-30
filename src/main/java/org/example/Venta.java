package org.example;

import java.util.ArrayList;

public class Venta {
    private int idVenta;
    private Cliente cliente;
    // MULTILISTA
    // Una venta puede contener varios productos.
    private ArrayList<Producto> productos;

    public Venta(int idVenta, Cliente cliente) {
        this.idVenta = idVenta;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    // Se agrega un producto a la venta actual.
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    // Se calcula el total de la venta
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    @Override
    public String toString() {
        String texto = "\nVENTA #" + idVenta +
                "\nCliente: " + cliente.getNombre() +
                "\nProductos:\n";

        for (Producto p : productos) {
            texto += "- " + p.getNombre() + " | S/" + p.getPrecio() + "\n";
        }

        texto += "TOTAL: S/" + calcularTotal();
        return texto;

    }
}
