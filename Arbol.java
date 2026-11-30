public class Arbol {
    private Nodo raiz;

    public Arbol(String nombreRaiz) {
        raiz = new Nodo(nombreRaiz);
    }

    // Busca un nodo por nombre
    public Nodo buscar(String nombre) {
        return buscar(raiz, nombre);
    }

    private Nodo buscar(Nodo actual, String nombre) {
        if (actual.getNombre().equalsIgnoreCase(nombre)) {
            return actual;                        // lo encontré
        }
        for (int i = 0; i < actual.getNumHijos(); i++) {
            Nodo r = buscar(actual.getHijo(i), nombre);
            if (r != null) {
                return r;                         // lo encontró un hijo
            }
        }
        return null;                              // no está por aquí
    }

    // Inserta un nodo nuevo como hijo de "padre"
    public boolean insertar(String padre, String nombre) {
        Nodo p = buscar(padre);
        if (p == null) {
            return false;                         // ese padre no existe
        }
        p.agregarHijo(new Nodo(nombre));
        return true;
    }

    // Altura: cuántos niveles hay debajo de la raíz
    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo n) {
        if (n.esHoja()) {
            return 0;                             // una hoja no tiene nada abajo
        }
        int max = 0;
        for (int i = 0; i < n.getNumHijos(); i++) {
            max = Math.max(max, altura(n.getHijo(i)));
        }
        return max + 1;                           // el camino más largo + 1
    }

    // Cuenta todos los nodos
    public int contarNodos() {
        return contarNodos(raiz);
    }

    private int contarNodos(Nodo n) {
        int total = 1;                            // yo mismo
        for (int i = 0; i < n.getNumHijos(); i++) {
            total = total + contarNodos(n.getHijo(i));
        }
        return total;
    }

    // Cuenta las hojas (nodos sin hijos)
    public int contarHojas() {
        return contarHojas(raiz);
    }

    private int contarHojas(Nodo n) {
        if (n.esHoja()) {
            return 1;                             // caso base: soy una hoja
        }
        int total = 0;
        for (int i = 0; i < n.getNumHijos(); i++) {
            total = total + contarHojas(n.getHijo(i));
        }
        return total;
    }
}