public class CuentaBancaria {
    private String numeroCuenta;
    private double saldo;
    private string titular;
    
    public Cuentabancaria (String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = 0.0;
    }
     // metodo para depositar
     public void Depositar(double cantidad) {
        if cantidad >0 {
            this.saldo += cantidad;
            System.out.println("deposito de $ "cantidad + "realizado. Saldo actual: $" + this.saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.")
    
        }
     }
        // metodo para retirar
            public void retirar(double cantidad) {
        if (cantidad > 0) {
            if (this.saldo >= cantidad) {
                this.saldo -= cantidad;
                System.out.println("Retiro de $" + cantidad + " realizado. Saldo actual: $" + this.saldo);
            } else {
                System.out.println("Saldo insuficiente. No se puede retirar $" + cantidad);
            }
        } else {
            System.out.println("La cantidad a retirar debe ser positiva.");
        }
    }
    public double consultarSaldo() {
        System.out.println("Saldo actual de la cuenta " + this.numeroCuenta + ": $" + this.saldo);
        return this.saldo;
    }

    // Getters (opcional, pero buena práctica)
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }
}