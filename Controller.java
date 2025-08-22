import java.util.ArrayList;

public class ControladorReservas {
    private ArrayList<CanchasDeportivas> canchas;
    private ArrayList<Reservas> reservas;
    private ListaEspera listaEspera;

    public ControladorReservas() {
        canchas = new ArrayList<>();
        reservas = new ArrayList<>();
        listaEspera = new ListaEspera();
    }

    public void agregarCancha(CanchasDeportivas c) {
        canchas.add(c);
    }

    public void registrarReserva(Reservas r) {
        boolean asignada = false;
        for (CanchasDeportivas c : canchas) {
            if (c.getCapacidadMaxima() >= 10 && r.isDepositoPagado()) { // regla simplificada
                r.asignarCancha(c);
                reservas.add(r);
                asignada = true;
                System.out.println("Reserva asignada exitosamente a la cancha #" + c.getNumero());
                break;
            }
        }
        if (!asignada) {
            listaEspera.encolar(r);
            System.out.println("No hay cancha disponible, se agregó a la lista de espera.");
        }
    }

    public void cancelarReserva(String nombreEvento) {
        Reservas encontrada = null;
        for (Reservas r : reservas) {
            if (r.getNombreEvento().equalsIgnoreCase(nombreEvento)) {
                encontrada = r;
                break;
            }
        }
        if (encontrada != null) {
            reservas.remove(encontrada);
            System.out.println("Reserva cancelada: " + nombreEvento);

            if (!listaEspera.estaVacia()) {
                Reservas enEspera = listaEspera.desencolar();
                enEspera.asignarCancha(encontrada.getCanchaAsignada());
                reservas.add(enEspera);
                System.out.println("Se reasignó la cancha al evento en espera: " + enEspera.getNombreEvento());
            }
        } else {
            System.out.println("No se encontró la reserva.");
        }
    }

    public void mostrarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
        } else {
            System.out.println("Reservas registradas:");
            for (Reservas r : reservas) {
                System.out.println(" - " + r);
            }
        }
    }

    public void mostrarListaEspera() {
        listaEspera.mostrarListaEspera();
    }
}