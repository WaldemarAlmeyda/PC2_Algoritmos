package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // HASHMAP
    // Se utiliza para almacenar los productos usando su codigo como clave.
    // Esto permite acceder rapidamente a un producto sin recorrer toda la lista.
    static HashMap<String, Producto> mapaProductos = new HashMap<>();

    // HASHSET
    // Se usa para guardar categorias unicas de productos.
    // El HashSet evita automaticamente elementos repetidos.
    static HashSet<String> categorias = new HashSet<>();

    // LISTA NORMAL
    // Aqui se almacenan todos los productos registrados.
    // Esta lista se usa para aplicar las busquedas secuenciales.
    static ArrayList<Producto> listaProductos = new ArrayList<>();

    // INDICES
    // Este HashMap funciona como una tabla indice.
    // Guarda el codigo del producto y la posicion donde se encuentra en la lista.
    static HashMap<String, Integer> indicesProductos = new HashMap<>();
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Venta> ventas = new ArrayList<>();
    static int contadorVentas = 1;

    static void main() {
        int opcion;
        do {
            System.out.println("\n===== RESTAURANTE =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Registrar cliente");
            System.out.println("5. Registrar venta");
            System.out.println("6. Mostrar ventas");
            System.out.println("7. Buscar por categoria");
            System.out.println("8. Ver categorias");
            System.out.println("9. Salir");

            System.out.print("Seleccione: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    mostrarProductos();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    registrarCliente();
                    break;
                case 5:
                    registrarVenta();
                    break;
                case 6:
                    mostrarVentas();
                    break;
                case 7:
                    buscarPorCategoria();
                    break;
                case 8:
                    mostrarCategorias();
                    break;
                case 9:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 9);
    }

    public static void registrarProducto() {
        System.out.print("Codigo: ");
        String codigo = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Categoria: ");
        String categoria = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("Stock: ");
        int stock = sc.nextInt();

        sc.nextLine();

        Producto producto = new Producto(codigo, nombre, categoria, precio, stock);

        // HASHMAP
        // Se agrega el producto al HashMap para tener acceso rapido por codigo.
        mapaProductos.put(codigo, producto);

        // HASHSET
        // Se guarda la categoria en el HashSet.
        // Si la categoria ya existe, no se repetira.
        categorias.add(categoria);

        // LISTA
        // Se agrega el producto a la lista general.
        listaProductos.add(producto);

        // INDICE
        // Se registra la posicion del producto dentro de la lista.
        // Esto permite aplicar busqueda con indices.
        indicesProductos.put(codigo, listaProductos.size() - 1);
        System.out.println("Producto registrado");
    }

    public static void mostrarProductos() {
        if (listaProductos.isEmpty()) {
            System.out.println("No hay productos");
            return;
        }

        for (Producto p : listaProductos) {
            System.out.println(p);
        }
    }

    public static void buscarProducto() {
        System.out.print("Ingrese codigo: ");
        String codigo = sc.nextLine();

        System.out.println("\n1. Buscar por bloques");
        System.out.println("2. Buscar con indice");
        System.out.println("3. Buscar con HashMap");
        System.out.println("4. Transformacion de clave");
        System.out.print("Seleccione metodo: ");

        int metodo = sc.nextInt();
        sc.nextLine();

        Producto producto = null;

        switch (metodo) {
            case 1:
                // BUSQUEDA SECUENCIAL POR BLOQUES:
                // Divide la lista en pequeños bloques para reducir el recorrido.
                producto = Busquedas.busquedaPorBloques(listaProductos, codigo);
                break;
            case 2:
                // BUSQUEDA CON INDICES:
                // Busca primero la posicion del producto usando el indice
                // y luego accede directamente al elemento en la lista.
                producto = Busquedas.busquedaConIndice( listaProductos, indicesProductos, codigo );
                break;
            case 3:
                // HASHMAP:
                // Permite encontrar el producto directamente mediante su clave.
                producto = mapaProductos.get(codigo);
                break;
            case 4:
                // TRANSFORMACION DE CLAVES:
                // Se transforma el codigo del producto en una posicion numerica.
                int posicion = Busquedas.transformarClave(codigo, 10);
                System.out.println("Posicion generada: " + posicion);
                producto = mapaProductos.get(codigo);
                break;
        }

        if (producto != null) {
            System.out.println(producto);
        } else {
            System.out.println("Producto no encontrado");
        }
    }

    public static void registrarCliente() {
        System.out.print("DNI: ");
        String dni = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        Cliente cliente = new Cliente(dni, nombre, telefono);
        clientes.add(cliente);
        System.out.println("Cliente registrado");

    }

    public static void registrarVenta() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes");
            return;
        }

        if (listaProductos.isEmpty()) {
            System.out.println("No hay productos");
            return;
        }

        System.out.print("Ingrese DNI del cliente: ");
        String dni = sc.nextLine();

        Cliente clienteEncontrado = null;

        for (Cliente c : clientes) {
            if (c.getDni().equals(dni)) {
                clienteEncontrado = c;
                break;
            }
        }

        if (clienteEncontrado == null) {
            System.out.println("Cliente no encontrado");
            return;
        }

        Venta venta = new Venta(contadorVentas++, clienteEncontrado);
        String continuar;
        do {
            mostrarProductos();
            System.out.print("Codigo producto: ");
            String codigo = sc.nextLine();

            Producto producto = mapaProductos.get(codigo);
            if (producto != null) {
                venta.agregarProducto(producto);
                System.out.println("Producto agregado");
            } else {
                System.out.println("Producto no existe");
            }

            System.out.print("Desea agregar otro producto? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        ventas.add(venta);
        clienteEncontrado.agregarVenta(venta);
        System.out.println("Venta registrada"); }

    public static void mostrarVentas() {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas");
            return;
        }

        for (Venta v : ventas) {
            System.out.println(v);
        }
    }

    // LISTA INVERTIDA
    public static void buscarPorCategoria() {
        System.out.print("Ingrese categoria: ");
        String categoriaBuscada = sc.nextLine();

        // LISTA INVERTIDA:
        // Relaciona una categoria con varios productos.
        // Esto permite mostrar todos los productos pertenecientes
        // a una categoria especifica.
        HashMap<String, ArrayList<Producto>> listaInvertida = new HashMap<>();

        for (Producto p : listaProductos) {
            // Si la categoria aun no existe en la lista invertida,
            // se crea una nueva lista para almacenar productos.
            listaInvertida.putIfAbsent( p.getCategoria(), new ArrayList<>() );

            // Se agrega el producto dentro de la categoria correspondiente.
            listaInvertida.get(p.getCategoria()).add(p);
        }

        ArrayList<Producto> productosCategoria = listaInvertida.get(categoriaBuscada);

        if (productosCategoria == null) {
            System.out.println("No existe categoria");
        } else {
            System.out.println("\nPRODUCTOS:");

            for (Producto p : productosCategoria) {
                System.out.println(p);
            }
        }
    }

    public static void mostrarCategorias() {
        System.out.println("\nCATEGORIAS:");

        for (String categoria : categorias) {
            System.out.println("- " + categoria);
        }
    }
}
