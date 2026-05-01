public class ListaSimple<T> {
    private Nodo<T> cabeza;

    public ListaSimple() {
        this.cabeza = null;
    }

    public void insertar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        nuevoNodo.setNodoSiguiente(cabeza);
        cabeza = nuevoNodo;
    }

    public boolean buscar(T objetivo) {
        return buscarRecursivo(cabeza, objetivo);
    }

    private boolean buscarRecursivo(Nodo<T> actual, T objetivo) {
        if (actual == null) {
            return false;
        }

        if (actual.getDato().equals(objetivo)) {
            return true;
        }

        return buscarRecursivo(actual.getNodoSiguiente(), objetivo);
    }

    public Nodo<T> getCabeza() {
        return cabeza;
    }
    public void eliminarCabeza() {
        if (cabeza != null) {
            cabeza = cabeza.getNodoSiguiente();
        }
    }
}
