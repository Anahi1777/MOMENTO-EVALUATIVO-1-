public class perfume {
    public class Perfume {
 
    private String nombre;
    private String marca;
    private double capacidad; // en ml
    private double precio;

    public Perfume(String nombre, String marca, double capacidad, double precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.capacidad = capacidad;
        this.precio = precio;
    }

    public void aplicarPerfume(double cantidad) {
        if (cantidad > 0 && cantidad <= capacidad) {
            capacidad -= cantidad;
            System.out.println("Has usado " + cantidad + "ml. Quedan: " + capacidad + "ml.");
        } else {
            System.out.println("No queda suficiente perfume.");
        }
    }

    public double consultarCantidadRestante() {
        return capacidad;
    }

    public void ajustarPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precio = nuevoPrecio;
        }
    }
}
    
}
