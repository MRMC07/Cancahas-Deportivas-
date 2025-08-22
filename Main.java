import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ControladorReservas controlador = new ControladorReservas();
        Scanner sc = new Scanner(System.in);

        // Inicializar con 4 canchas
        controlador.agregarCancha(new CanchasDeportivas(1, "Futbol", 22, 150));
        controlador.agregarCancha(new CanchasDeportivas(2, "Tenis", 4, 75));
        controlador.agregarCancha(new CanchasDeportivas(3, "Baloncesto", 10, 120));
        controlador.agregarCancha(new CanchasDeportivas(4, "Futbol", 22, 200));

        int opcion;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar reserva");
            System.out.println("2. Cancelar reserva");
            System.out.println("3. Mostrar reservas");
            System.out.println("4. Mostrar lista de espera");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Responsable: ");
                    String resp = sc.nextLine();
                    System.out.print("Nombre del evento: ");
                    String evento = sc.nextLine();
                    System.out.print("Tipo de evento: ");
                    String tipo = sc.nextLine();
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();
                    System.out.print("Hora inicio (HH:MM): ");
                    String hInicio = sc.nextLine();
                    System.out.print("Hora fin (HH:MM): ");
                    String hFin = sc.nextLine();
                    System.out.print("Depósito pagado (true/false): ");
                    boolean deposito = sc.nextBoolean();

                    Reservas r = new Reservas(resp, evento, tipo, fecha, hInicio, hFin, deposito);
                    controlador.registrarReserva(r);
                    break;
                case 2:
                    System.out.print("Nombre del evento a cancelar: ");
                    String nombreCancel = sc.nextLine();
                    controlador.cancelarReserva(nombreCancel);
                    break;
                case 3:
                    controlador.mostrarReservas();
                    break;
                case 4:
                    controlador.mostrarListaEspera();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}