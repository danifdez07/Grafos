public class Main {
    public static void main(String[] args) {


        Grafo miGrafo = new Grafo();

        miGrafo.agregarTripleta(new Tripleta("Albert Einstein", "nacio_en", "Ulm"));
        miGrafo.agregarTripleta(new Tripleta("Albert Einstein", "ocupacion", "Fisico"));
        miGrafo.agregarTripleta(new Tripleta("Albert Einstein", "gano", "Premio Nobel de Fisica"));
        miGrafo.agregarTripleta(new Tripleta("Premio Nobel de Fisica", "pertenece_a", "Categoria Fisica"));

        miGrafo.agregarTripleta(new Tripleta("Max Born", "nacio_en", "Ulm"));
        miGrafo.agregarTripleta(new Tripleta("Max Born", "ocupacion", "Fisico"));
        miGrafo.agregarTripleta(new Tripleta("Max Born", "gano", "Premio Nobel de Fisica"));

        miGrafo.agregarTripleta(new Tripleta("Marie Curie", "nacio_en", "Varsovia"));
        miGrafo.agregarTripleta(new Tripleta("Marie Curie", "ocupacion", "Quimica"));
        miGrafo.agregarTripleta(new Tripleta("Marie Curie", "gano", "Premio Nobel de Quimica"));
        miGrafo.agregarTripleta(new Tripleta("Premio Nobel de Quimica", "pertenece_a", "Categoria Quimica"));

        miGrafo.agregarTripleta(new Tripleta("Ernest Hemingway", "nacio_en", "Illinois"));
        miGrafo.agregarTripleta(new Tripleta("Ernest Hemingway", "ocupacion", "Escritor"));
        miGrafo.agregarTripleta(new Tripleta("Ernest Hemingway", "gano", "Premio Nobel de Literatura"));
        miGrafo.agregarTripleta(new Tripleta("Premio Nobel de Literatura", "pertenece_a", "Categoria Literatura"));



        System.out.println("=================================================");
        System.out.println("PREGUNTA 1: Camino mínimo entre A y B");
        System.out.println("=================================================");
        System.out.println("¿Cuál es el camino entre Marie Curie y Categoria Fisica?");
        miGrafo.caminoMinimo("Marie Curie", "Categoria Fisica");

        System.out.println("\n¿Cuál es el camino entre Max Born y Categoria Fisica?");
        miGrafo.caminoMinimo("Max Born", "Categoria Fisica");



        System.out.println("\n=================================================");
        System.out.println("PREGUNTA 2: Grafo disjunto vs conexo desde fichero");
        System.out.println("=================================================");

        Grafo grafoConexo = new Grafo();
        grafoConexo.cargarDesdefichero("datos_conexo.txt");
        System.out.print("datos_conexo.txt   → ¿Es disjunto? ");
        System.out.println(grafoConexo.esDisjunto() ? "SI (disjunto)" : "NO (conexo)");

        Grafo grafoDisjunto = new Grafo();
        grafoDisjunto.cargarDesdefichero("datos_disjunto.txt");
        System.out.print("datos_disjunto.txt → ¿Es disjunto? ");
        System.out.println(grafoDisjunto.esDisjunto() ? "SI (disjunto)" : "NO (conexo)");



        System.out.println("\n=================================================");
        System.out.println("PREGUNTA 3: Físico nacido en la misma ciudad que Einstein");
        System.out.println("=================================================");
        Ayudagrafo.buscarFisicoMismaCiudadEinstein(miGrafo);


        System.out.println("\n=================================================");
        System.out.println("PREGUNTA 4: Tripleta Antonio + lugares de nacimiento");
        System.out.println("=================================================");
        System.out.println("Añadiendo: <persona:Antonio, nace_en, lugar:Villarrubia de los Caballeros>");
        Ayudagrafo.listarLugaresNacimiento(miGrafo);

        System.out.println("\nCaminos recorridos para listar lugares de nacimiento:");
        System.out.println("  Para cada persona → buscar tripleta con predicado 'nace_en' o 'nacio_en'");
        System.out.println("  Ejemplo: Einstein → [nacio_en] → Ulm          (1 salto)");
        System.out.println("  Ejemplo: Antonio  → [nace_en]  → Villarrubia  (1 salto)");


        System.out.println("\n=================================================");
        System.out.println("PREGUNTA 5: Tipos de nodos del grafo");
        System.out.println("=================================================");

        System.out.println("Nodos PERSONA (tienen predicado 'ocupacion'):");
        Nodo<Tripleta> actual = miGrafo.getTodasLasTripletas().getCabeza();
        ListaSimple<String> personasVistas = new ListaSimple<>();
        while (actual != null) {
            Tripleta t = actual.getDato();
            if (t.getPredicado().equals("ocupacion") && !personasVistas.buscar(t.getSujeto())) {
                System.out.println("  - " + t.getSujeto() + " (" + t.getObjeto() + ")");
                personasVistas.insertar(t.getSujeto());
            }
            actual = actual.getNodoSiguiente();
        }

        System.out.println("Nodos LUGAR (aparecen como objeto de 'nacio_en' o 'nace_en'):");
        actual = miGrafo.getTodasLasTripletas().getCabeza();
        ListaSimple<String> lugaresVistos = new ListaSimple<>();
        while (actual != null) {
            Tripleta t = actual.getDato();
            if ((t.getPredicado().equals("nacio_en") || t.getPredicado().equals("nace_en"))
                    && !lugaresVistos.buscar(t.getObjeto())) {
                System.out.println("  - " + t.getObjeto());
                lugaresVistos.insertar(t.getObjeto());
            }
            actual = actual.getNodoSiguiente();
        }

        System.out.println("Nodos PREMIO (aparecen como objeto de 'gano'):");
        actual = miGrafo.getTodasLasTripletas().getCabeza();
        ListaSimple<String> premiosVistos = new ListaSimple<>();
        while (actual != null) {
            Tripleta t = actual.getDato();
            if (t.getPredicado().equals("gano") && !premiosVistos.buscar(t.getObjeto())) {
                System.out.println("  - " + t.getObjeto());
                premiosVistos.insertar(t.getObjeto());
            }
            actual = actual.getNodoSiguiente();
        }



        System.out.println("\n=================================================");
        System.out.println("PREGUNTA 6: Ontología");
        System.out.println("=================================================");
        System.out.println("Una ontología define los TIPOS de nodos y relaciones permitidos en el grafo.");
        System.out.println("Relación con grafos: la ontología es el 'esquema' del grafo de conocimiento.");
        System.out.println("");
        System.out.println("Ontología para este problema:");
        System.out.println("  Clases    → Persona, Lugar, Premio, Categoria");
        System.out.println("  Relaciones→ nacio_en(Persona,Lugar)");
        System.out.println("              gano(Persona,Premio)");
        System.out.println("              pertenece_a(Premio,Categoria)");
        System.out.println("              ocupacion(Persona,String)");
        System.out.println("");
        System.out.println("Con la ontología podríamos:");
        System.out.println("  - Validar que solo Personas ganan Premios");
        System.out.println("  - Validar que solo Lugares aparecen en nacio_en");
        System.out.println("  - Hacer inferencias: si X gano Premio de Fisica → X es Fisico");
    }
}
