public class Main {
    public static void main(String[] args) {
        // Raiz del arbol (nivel 0)
        Arbol catalogo = new Arbol("Tienda de Ropa");

        // ---------- Nivel 1: categorias ----------
        catalogo.insertar("Tienda de Ropa", "Chamarras y Abrigos");
        catalogo.insertar("Tienda de Ropa", "Blusas, Tops y Camisas");
        catalogo.insertar("Tienda de Ropa", "Vestidos");
        catalogo.insertar("Tienda de Ropa", "Pantalones y Shorts");
        catalogo.insertar("Tienda de Ropa", "Faldas");
        catalogo.insertar("Tienda de Ropa", "Conjuntos");

        // ---------- Chamarras y Abrigos ----------
        catalogo.insertar("Chamarras y Abrigos", "Chamarras");
        catalogo.insertar("Chamarras", "Chamarra - Tipo bomber");
        catalogo.insertar("Chamarras", "Chamarra - Cropped / corta");
        catalogo.insertar("Chamarras", "Chamarra - Tipo gamuza");
        catalogo.insertar("Chamarras", "Chamarra - Estilo militar / Napoleon");
        catalogo.insertar("Chamarras", "Chamarra - Mezclilla");
        catalogo.insertar("Chamarras", "Chamarra - Tipo polo");
        catalogo.insertar("Chamarras y Abrigos", "Saco / Blazer");
        catalogo.insertar("Chamarras y Abrigos", "Cardigan / Ensamble largo");

        // ---------- Blusas, Tops y Camisas ----------
        catalogo.insertar("Blusas, Tops y Camisas", "Tops");
        catalogo.insertar("Tops", "Top - Halter / cuello alto");
        catalogo.insertar("Tops", "Top - Corset");

        catalogo.insertar("Blusas, Tops y Camisas", "Blusas");
        catalogo.insertar("Blusas", "Blusa - Casual basica");
        catalogo.insertar("Blusas", "Blusa - Manga larga / sueter ligero");
        catalogo.insertar("Blusas", "Blusa - Tipo polo");
        catalogo.insertar("Blusas", "Blusa - Asimetrica / caida fluida");

        catalogo.insertar("Blusas, Tops y Camisas", "Camisas");
        catalogo.insertar("Camisas", "Camisa - De vestir lisa / satinada");
        catalogo.insertar("Camisas", "Camisa - De rayas / estampada");

        // ---------- Vestidos ----------
        catalogo.insertar("Vestidos", "Vestido - Mezclilla");
        catalogo.insertar("Vestidos", "Vestido - Corto casual / boho");
        catalogo.insertar("Vestidos", "Vestido - Midi / largo de vestir");
        catalogo.insertar("Vestidos", "Vestido - Estampado / animal print");

        // ---------- Pantalones y Shorts ----------
        catalogo.insertar("Pantalones y Shorts", "Pantalon - De vestir / palazzo");
        catalogo.insertar("Pantalones y Shorts", "Jeans - Wide leg / baggy");
        catalogo.insertar("Pantalones y Shorts", "Bermuda / Culotte");
        catalogo.insertar("Pantalones y Shorts", "Short - Casual / de vestir");

        // ---------- Faldas ----------
        catalogo.insertar("Faldas", "Minifalda - Casual / recta");
        catalogo.insertar("Faldas", "Falda - Midi de vestir");
        catalogo.insertar("Faldas", "Falda - Tipo piel (vinipiel)");

        // ---------- Conjuntos ----------
        catalogo.insertar("Conjuntos", "Conjunto - De vestir / sastreria");
        catalogo.insertar("Conjuntos", "Conjunto - Casual / chic (falda o short)");
        catalogo.insertar("Conjuntos", "Conjunto - De mezclilla");
        catalogo.insertar("Conjuntos", "Conjunto - Deportivo / loungewear");

        // ---------- Resultados ----------
        System.out.println("=== Catalogo Tienda de Ropa ===");
        System.out.println("Nodos:  " + catalogo.contarNodos());
        System.out.println("Hojas:  " + catalogo.contarHojas());
        System.out.println("Altura: " + catalogo.altura());

        // Busqueda de un producto que SI existe
        System.out.println("Buscar 'Top - Corset': "
                + (catalogo.buscar("Top - Corset") != null ? "encontrado" : "no existe"));

        // Busqueda de un producto que NO existe
        System.out.println("Buscar 'Gabardina': "
                + (catalogo.buscar("Gabardina") != null ? "encontrado" : "no existe"));

        // Insertar con un padre que no existe (debe dar false)
        System.out.println("Insertar en 'Zapatos': "
                + catalogo.insertar("Zapatos", "Tenis blancos"));
    }
}
