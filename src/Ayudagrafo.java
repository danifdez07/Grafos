public class Ayudagrafo {

    public static void buscarFisicoMismaCiudadEinstein(Grafo grafo) {
        String ciudadEinstein = "";

        Nodo<Tripleta> actual = grafo.getTodasLasTripletas().getCabeza();
        while (actual != null) {
            Tripleta t = actual.getDato();
            if (t.getSujeto().equals("Albert Einstein") && t.getPredicado().equals("nacio_en")) {
                ciudadEinstein = t.getObjeto();
                break;
            }
            actual = actual.getNodoSiguiente();
        }

        if (ciudadEinstein.isEmpty()) {
            System.out.println("No hay registro de la ciudad de Einstein.");
            return;
        }

        System.out.println("Físicos nacidos en " + ciudadEinstein + ":");
        actual = grafo.getTodasLasTripletas().getCabeza();

        while (actual != null) {
            Tripleta t = actual.getDato();
            if (t.getPredicado().equals("nacio_en") && t.getObjeto().equals(ciudadEinstein)
                    && !t.getSujeto().equals("Albert Einstein")) {
                String posibleFisico = t.getSujeto();
                if (esFisico(grafo, posibleFisico)) {
                    System.out.println("- " + posibleFisico);
                }
            }
            actual = actual.getNodoSiguiente();
        }
    }

    private static boolean esFisico(Grafo grafo, String nombre) {
        Nodo<Tripleta> actual = grafo.getTodasLasTripletas().getCabeza();
        while (actual != null) {
            Tripleta t = actual.getDato();
            if (t.getSujeto().equals(nombre) && t.getPredicado().equals("ocupacion")
                    && t.getObjeto().equals("Fisico")) {
                return true;
            }
            actual = actual.getNodoSiguiente();
        }
        return false;
    }

    public static void listarLugaresNacimiento(Grafo grafo) {
        grafo.agregarTripleta(new Tripleta("persona:Antonio", "nace_en", "lugar:Villarrubia de los Caballeros"));

        System.out.println("\nLugares de nacimiento registrados en el grafo:");

        Nodo<Tripleta> actual = grafo.getTodasLasTripletas().getCabeza();
        while (actual != null) {
            Tripleta t = actual.getDato();
            if (t.getPredicado().equals("nace_en") ||
                    t.getPredicado().equals("nacio_en") ||
                    t.getPredicado().equals("nació_en")) {
                System.out.println("- " + t.getSujeto() + " nació en " + t.getObjeto());
            }
            actual = actual.getNodoSiguiente();
        }
    }
}
