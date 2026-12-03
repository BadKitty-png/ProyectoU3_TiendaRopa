// clase Nodo: representa cada cajita del arbol.
// cada nodo guarda su nombre y la lista de sus hijos.
// no usamos ArrayList porque el proyecto no lo permite, por eso usamos un arreglo normal.
public class Nodo {
    private String nombre;     // nombre del nodo (categoria o producto)
    private Nodo[] hijos;      // arreglo donde se guardan los hijos
    private int numHijos;      // cuantos hijos tiene en este momento

    // Constructor: crea un nodo nuevo sin hijos
    public Nodo(String nombre) {
        this.nombre = nombre;
        this.hijos = new Nodo[2];   // empieza con espacio para 2 hijos
        this.numHijos = 0;
    }

    // Getters: permiten leer los datos sin tocar los atributos privados (encapsulamiento)
    public String getNombre() { return nombre; }
    public int getNumHijos() { return numHijos; }
    public Nodo getHijo(int i) { return hijos[i]; }

    // Un nodo es hoja si no tiene ningun hijo
    public boolean esHoja() { return numHijos == 0; }

    // Agrega un hijo al final del arreglo
    public void agregarHijo(Nodo hijo) {
        // Si el arreglo ya esta lleno, se crea uno del doble de tamano
        // y se copian los hijos que ya tenia
        if (numHijos == hijos.length) {
            Nodo[] nuevo = new Nodo[hijos.length * 2];
            for (int i = 0; i < numHijos; i++) nuevo[i] = hijos[i];
            hijos = nuevo;
        }
        hijos[numHijos] = hijo;
        numHijos++;
    }
}
