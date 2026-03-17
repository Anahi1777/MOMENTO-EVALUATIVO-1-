public class ReservaHotel {
    private String nombreHotel;
    private String fechaEntrada;
    private String fechaSalida;
    private int numeroHabitacion;

    public ReservaHotel(String nombreHotel, String fechaEntrada, String fechaSalida, int numeroHabitacion) {
        this.nombreHotel = nombreHotel;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHabitacion = numeroHabitacion;
    }

    public void mostrarDetallesReserva() {
        System.out.println("Hotel: " + this.nombreHotel);
        System.out.println("Fecha de Entrada: " + this.fechaEntrada);
        System.out.println("Fecha de Salida: " + this.fechaSalida);
        System.out.println("Número de Habitación: " + this.numeroHabitacion);
    }

    public String getNombreHotel() {
        return nombreHotel;
    }

    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }
    
}
