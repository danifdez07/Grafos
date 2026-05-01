public class Nodo<T> {
    private Nodo<T> nodoSiguiente;;
    private T dato;
    public  Nodo (T dato){
        this.nodoSiguiente=null;
        this.dato = dato;
    }


    public Nodo<T> getNodoSiguiente() {
        return nodoSiguiente;
    }
    public T getDato() {
        return dato;
    }
    public void setDato(T dato) {
        this.dato = dato;
    }

    public void setNodoSiguiente(Nodo<T> nodoSiguiente) {
        this.nodoSiguiente = nodoSiguiente;
    }
}
