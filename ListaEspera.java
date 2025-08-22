import java.util.LinkedList;
import java.util.Queue;

public class ListaEspera {
    private Queue<Reservas> cola;

    public ListaEspera() {
        cola = new LinkedList<>();
    }

    public void encolar(Reservas r) {
        cola.add(r);
    }

    public Reservas desencolar() {
        return cola.poll();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }

    public void mostrarListaEspera() {
        if (cola.isEmpty()) {
            System.out.println("No hay reservas en espera.");
        } else {
            System.out.println("Reservas en espera:");
            for (Reservas r : cola) {
                System.out.println(" - " + r);
            }
        }
    }
}