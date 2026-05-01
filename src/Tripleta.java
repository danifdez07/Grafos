public class Tripleta {
    private String predicado;
    private String sujeto;
    private String objeto;

    public Tripleta(String sujeto, String predicado, String objeto){
        this.sujeto = sujeto;
        this.predicado = predicado;
        this.objeto = objeto;
    }

    public String getObjeto() {
        return objeto;
    }

    public String getPredicado() {
        return predicado;
    }

    public String getSujeto() {
        return sujeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public void setPredicado(String predicado) {
        this.predicado = predicado;
    }

    public void setSujeto(String sujeto) {
        this.sujeto = sujeto;
    }

    @Override
    public String toString() {
        return "<" + sujeto + ", " + predicado + ", " + objeto + ">";
    }
}
