public class Main {
    public static void main(String[] args) {
        Arbol catalogo = new Arbol("Ropa");
        catalogo.insertar("Ropa", "Mujer");
        catalogo.insertar("Ropa", "Hombre");
        catalogo.insertar("Mujer", "Blusas");
        catalogo.insertar("Mujer", "Vestidos");
        catalogo.insertar("Hombre", "Camisas");

        System.out.println("Nodos: " + catalogo.contarNodos());
        System.out.println("Hojas: " + catalogo.contarHojas());
        System.out.println("Altura: " + catalogo.altura());
        System.out.println("Existe Blusas: " + (catalogo.buscar("Blusas") != null));
    }
}