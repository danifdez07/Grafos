public class Grafo {
    private ListaSimple<Tripleta> todasLasTripletas;

    public Grafo() {
        this.todasLasTripletas = new ListaSimple<>();
    }

    public void agregarTripleta(Tripleta nueva) {
        this.todasLasTripletas.insertar(nueva);
    }

    public void mostrarGrafo() {
        Nodo<Tripleta> actual = todasLasTripletas.getCabeza();
        while (actual != null) {
            System.out.println(actual.getDato().toString());
            actual = actual.getNodoSiguiente();
        }
    }

    public ListaSimple<Tripleta> obtenerVecinos(String sujetoObjetivo) {
        ListaSimple<Tripleta> vecinos = new ListaSimple<>();
        Nodo<Tripleta> actual = todasLasTripletas.getCabeza();

        obtenerVecinosRecursivo(actual, sujetoObjetivo, vecinos);
        return vecinos;
    }

    private void obtenerVecinosRecursivo(Nodo<Tripleta> actual, String objetivo, ListaSimple<Tripleta> listaVecinos) {
        if (actual == null) return;

        Tripleta t = actual.getDato();
        if (t.getSujeto().equals(objetivo) || t.getObjeto().equals(objetivo)) {
            listaVecinos.insertar(t);
        }

        obtenerVecinosRecursivo(actual.getNodoSiguiente(), objetivo, listaVecinos);
    }
    public ListaSimple<Tripleta> getTodasLasTripletas() {
        return todasLasTripletas;
    }
    public void caminoMinimo(String origen, String destino) {

        ListaSimple<String> cola = new ListaSimple<>();
        ListaSimple<String> visitados = new ListaSimple<>();

        cola.insertar(origen + "|" + origen);
        visitados.insertar(origen);

        caminoMinimoRecursivo(cola, visitados, destino);
    }

    private void caminoMinimoRecursivo(ListaSimple<String> cola, ListaSimple<String> visitados, String destino) {
        if (cola.getCabeza() == null) {
            System.out.println("No existe camino entre los nodos.");
            return;
        }


        String elemento = cola.getCabeza().getDato();
        cola.eliminarCabeza(); // <-- ver nota abajo

        String[] partes = elemento.split("\\|");
        String nodoActual = partes[0];
        String camino = partes[1];


        if (nodoActual.equals(destino)) {
            System.out.println("Camino mínimo encontrado: " + camino);
            return;
        }


        ListaSimple<Tripleta> vecinos = obtenerVecinos(nodoActual);
        Nodo<Tripleta> actual = vecinos.getCabeza();

        while (actual != null) {
            Tripleta t = actual.getDato();


            String vecino = t.getSujeto().equals(nodoActual) ? t.getObjeto() : t.getSujeto();

            if (!visitados.buscar(vecino)) {
                visitados.insertar(vecino);
                cola.insertar(vecino + "|" + camino + " -> " + vecino);
            }
            actual = actual.getNodoSiguiente();
        }

        caminoMinimoRecursivo(cola, visitados, destino);

    }
    private ListaSimple<String> obtenerTodosLosNodos() {
        ListaSimple<String> nodos = new ListaSimple<>();
        Nodo<Tripleta> actual = todasLasTripletas.getCabeza();

        while (actual != null) {
            Tripleta t = actual.getDato();

            if (!nodos.buscar(t.getSujeto())) {
                nodos.insertar(t.getSujeto());
            }
            if (!nodos.buscar(t.getObjeto())) {
                nodos.insertar(t.getObjeto());
            }

            actual = actual.getNodoSiguiente();
        }
        return nodos;
    }

    private ListaSimple<String> bfsDesde(String inicio) {
        ListaSimple<String> visitados = new ListaSimple<>();
        ListaSimple<String> cola = new ListaSimple<>();

        visitados.insertar(inicio);
        cola.insertar(inicio);

        bfsDesdeRecursivo(cola, visitados);
        return visitados;
    }

    private void bfsDesdeRecursivo(ListaSimple<String> cola, ListaSimple<String> visitados) {
        if (cola.getCabeza() == null) return;

        String nodoActual = cola.getCabeza().getDato();
        cola.eliminarCabeza();

        ListaSimple<Tripleta> vecinos = obtenerVecinos(nodoActual);
        Nodo<Tripleta> actual = vecinos.getCabeza();

        while (actual != null) {
            Tripleta t = actual.getDato();
            String vecino = t.getSujeto().equals(nodoActual) ? t.getObjeto() : t.getSujeto();

            if (!visitados.buscar(vecino)) {
                visitados.insertar(vecino);
                cola.insertar(vecino);
            }
            actual = actual.getNodoSiguiente();
        }

        bfsDesdeRecursivo(cola, visitados);
    }

    public boolean esDisjunto() {
        ListaSimple<String> todosLosNodos = obtenerTodosLosNodos();

        if (todosLosNodos.getCabeza() == null) return false;

        String inicio = todosLosNodos.getCabeza().getDato();
        ListaSimple<String> visitados = bfsDesde(inicio);

        Nodo<String> actual = todosLosNodos.getCabeza();
        while (actual != null) {
            if (!visitados.buscar(actual.getDato())) {
                return true;
            }
            actual = actual.getNodoSiguiente();
        }
        return false;
    }
    public void cargarDesdefichero(String rutaFichero) {
        try {
            java.io.BufferedReader br = new java.io.BufferedReader(
                    new java.io.FileReader(rutaFichero)
            );
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 3) {
                    agregarTripleta(new Tripleta(partes[0].trim(), partes[1].trim(), partes[2].trim()));
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
}
