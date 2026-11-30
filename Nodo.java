public class Nodo {
    private String nombre;
    private Nodo[] hijos;
    private int numHijos;

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.hijos = new Nodo[2];
        this.numHijos = 0;
    }

   public String getNombre() { return nombre; }
   public int getNumHijos() { return numHijos; }
   public Nodo getHijo(int i) { return hijos[i]; }
   public boolean esHoja() { return numHijos == 0; }

    public void agregarHijo(Nodo hijo) {
        if (numHijos == hijos.length) {
            Nodo[] nuevo = new Nodo[hijos.length * 2];
            for (int i = 0; i < numHijos; i++) nuevo[i] = hijos[i];
            hijos = nuevo;
        }
        hijos[numHijos] = hijo;
        numHijos++;
    }
}