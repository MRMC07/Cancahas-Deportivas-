public class Reservas {
    private String responsable;
    private String nombreEvento;
    private String tipoEvento;
    private String horaInicio;
    private String horaFin;
    private String fecha;
    private CanchasDeportivas canchaAsignada;
    private boolean depositoPagado;

    public Reservas(String responsable, String nombreEvento, String tipoEvento, 
                    String fecha, String horaInicio, String horaFin, boolean depositoPagado) {
        this.responsable = responsable;
        this.nombreEvento = nombreEvento;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.depositoPagado = depositoPagado;
        this.canchaAsignada = null;
    }

    public String getResponsable() { return responsable; }
    public String getNombreEvento() { return nombreEvento; }
    public String getTipoEvento() { return tipoEvento; }
    public String getHoraInicio() { return horaInicio; }
    public String getHoraFin() { return horaFin; }
    public String getFecha() { return fecha; }
    public CanchasDeportivas getCanchaAsignada() { return canchaAsignada; }
    public boolean isDepositoPagado() { return depositoPagado; }

    public void asignarCancha(CanchasDeportivas cancha) {
        this.canchaAsignada = cancha;
    }

    @Override
    public String toString() {
        return "Evento: " + nombreEvento + " (" + tipoEvento + ") - Responsable: " + responsable +
               " Fecha: " + fecha + " " + horaInicio + "-" + horaFin +
               (canchaAsignada == null ? " [EN ESPERA]" : " Cancha: " + canchaAsignada.getNumero());
    }
} 