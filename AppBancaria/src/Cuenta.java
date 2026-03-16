public class Cuenta {

    String nombre;
    double saldo;

    public Cuenta(String nombre, double saldo) {
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("Fondos insuficientes");
        }
    }

    public void transferir(Cuenta destino, double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            destino.saldo += cantidad;
        } else {
            System.out.println("Fondos insuficientes para transferir");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo de " + nombre + ": " + saldo);
    }
}