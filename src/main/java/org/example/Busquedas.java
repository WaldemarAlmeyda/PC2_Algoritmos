package org.example;

import java.util.ArrayList;
import java.util.HashMap;

public class Busquedas {

    // BUSQUEDA SECUENCIAL POR BLOQUES
    // La lista se divide en bloques pequeños.
    // Luego se recorre cada bloque hasta encontrar el producto.
    public static Producto busquedaPorBloques(ArrayList<Producto> lista, String codigo) {
        int tamañoBloque = 3;

        for (int i = 0; i < lista.size(); i += tamañoBloque) {
            int fin = Math.min(i + tamañoBloque, lista.size());

            for (int j = i; j < fin; j++) {
                if (lista.get(j).getCodigo().equalsIgnoreCase(codigo)) {
                    return lista.get(j);
                }
            }
        }

        return null;
    }

    // BUSQUEDA CON INDICES
    // Primero se consulta el indice para obtener la posicion
    // del producto y despues se accede directamente a la lista.
    public static Producto busquedaConIndice( ArrayList<Producto> lista,
                                              HashMap<String, Integer> indices,
                                              String codigo ) {
        if (indices.containsKey(codigo)) {
            int posicion = indices.get(codigo);
            return lista.get(posicion);
        }

        return null;
    }

    // TRANSFORMACION DE CLAVES
    // Convierte el codigo del producto en una posicion numerica
    // utilizando el operador modulo.
    public static int transformarClave(String codigo, int tamañoTabla) {

        int numero = Integer.parseInt(codigo.substring(1));

        return numero % tamañoTabla;
    }
}
