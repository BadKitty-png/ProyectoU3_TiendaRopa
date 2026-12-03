// cllase Arbol: arbol N-ario (cada nodo puede tener muchos hijos).
// aqui estan las operaciones de la Fase 1: insertar, buscar, altura,
// contar nodos y contar hojas.
// todas usan la recursividad: cada metodo resuelve su nodo y le pide
// a cada hijo que resuelva su propio subarbol.
public class Arbol {
    private Nodo raiz;   // el nodo de hasta arriba (nivel 0), no tiene padre

    // Constructor: el arbol siempre empieza con su raiz
    public Arbol(String nombreRaiz) {
        raiz = new Nodo(nombreRaiz);
    }

    // ---------------- BUSCAR ----------------
    // Busca un nodo por nombre y lo regresa. Si no existe regresa null.
    // nota: por eso cada nodo debe tener un nombre unico. En el catalogo
    // "Mezclilla" se repetia, asi que usamos el nombre completo del producto
    // ("Chamarra - Mezclilla", "Vestido - Mezclilla").
    public Nodo buscar(String nombre) {
        return buscar(raiz, nombre);
    }

    private Nodo buscar(Nodo actual, String nombre) {
        // Caso base: este es el nodo que busco
        if (actual.getNombre().equalsIgnoreCase(nombre)) {
            return actual;
        }
        // Si no soy yo, le pregunto a cada uno de mis hijos
        for (int i = 0; i < actual.getNumHijos(); i++) {
            Nodo r = buscar(actual.getHijo(i), nombre);
            if (r != null) {
                return r;            // algun hijo lo encontro
            }
        }
        return null;                 // no esta en esta rama
    }

    // ---------------- INSERTAR ----------------
    // Inserta un nodo nuevo como hijo de "padre".
    // Primero busca al padre; si no existe regresa false y no inserta nada.
    // Por eso en Main se insertan primero las categorias y despues los productos:
    // si el padre todavia no existe, el hijo no se puede meter.
    public boolean insertar(String padre, String nombre) {
        Nodo p = buscar(padre);
        if (p == null) {
            return false;
        }
        p.agregarHijo(new Nodo(nombre));
        return true;
    }

    // ---------------- ALTURA ----------------
    // Nnumero de niveles entre la raiz y la hoja mas lejana.
    // En nuestro catalogo es 3 (Tienda de Ropa -> Chamarras y Abrigos -> Chamarras -> Bomber).
    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo n) {
        // Caso base: una hoja no tiene nada abajo, su altura es 0
        if (n.esHoja()) {
            return 0;
        }
        // Busco cual de mis hijos tiene el camino mas largo hacia abajo
        int max = 0;
        for (int i = 0; i < n.getNumHijos(); i++) {
            max = Math.max(max, altura(n.getHijo(i)));
        }
        return max + 1;              // el camino mas largo + el escalon hacia mi hijo
    }

    // ---------------- CONTAR NODOS ----------------
    // cuenta todas las cajitas del arbol: raiz, categorias, subcategorias y productos.
    // En nuestro catalogo da 42 (1 + 6 + 4 + 31).
    public int contarNodos() {
        return contarNodos(raiz);
    }

    private int contarNodos(Nodo n) {
        int total = 1;               // me cuento a mi mismo
        for (int i = 0; i < n.getNumHijos(); i++) {
            total = total + contarNodos(n.getHijo(i));   // mas los nodos de cada hijo
        }
        return total;
    }

    // ---------------- CONTAR HOJAS ----------------
    // cuenta solo los nodos sin hijos. En nuestro catalogo las hojas
    // son los productos, por eso da 31.
    // nota:todas las hojas son nodos, pero no todos los nodos son hojas.
    public int contarHojas() {
        return contarHojas(raiz);
    }

    private int contarHojas(Nodo n) {
        // caso base: si no tengo hijos, soy una hoja
        if (n.esHoja()) {
            return 1;
        }
        // Si tengo hijos, sumo las hojas que hay debajo de cada uno
        int total = 0;
        for (int i = 0; i < n.getNumHijos(); i++) {
            total = total + contarHojas(n.getHijo(i));
        }
        return total;
    }
}
