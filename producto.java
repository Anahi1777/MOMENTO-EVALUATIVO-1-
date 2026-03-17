public class producto {
    public class Producto {
    private String nombre;
    private String codigo;
    private int cantidadEnStock;
    private double precio;

    public Producto(String nombre, String codigo, int cantidadEnStock, double precio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.cantidadEnStock = cantidadEnStock;
        this.precio = precio;
    }

    public void añadirStock(int cantidad) {
        if (cantidad > 0) {
            this.cantidadEnStock += cantidad;
        }
    }

    public void reducirStock(int cantidad) {
        if (cantidad > 0 && cantidad <= cantidadEnStock) {
            this.cantidadEnStock -= cantidad;
        }
    }

    public double calcularValorInventario() {
        return cantidadEnStock * precio;
    }
}
    
}
