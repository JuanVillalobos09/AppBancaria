import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cuenta cuenta1 = new Cuenta("Cuenta 1", 1000);
        Cuenta cuenta2 = new Cuenta("Cuenta 2", 500);

        int opcion;

        do {

            System.out.println("\n--- BANCO ---");
            System.out.println("1. Depositar en Cuenta 1");
            System.out.println("2. Depositar en Cuenta 2");
            System.out.println("3. Retirar de Cuenta 1");
            System.out.println("4. Retirar de Cuenta 2");
            System.out.println("5. Transferir de Cuenta 1 a Cuenta 2");
            System.out.println("6. Transferir de Cuenta 2 a Cuenta 1");
            System.out.println("7. Ver saldos");
            System.out.println("8. Salir");

            opcion = sc.nextInt();

            double cantidad;

            switch (opcion) {

                case 1:
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextDouble();
                    cuenta1.depositar(cantidad);
                    break;

                case 2:
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextDouble();
                    cuenta2.depositar(cantidad);
                    break;

                case 3:
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextDouble();
                    cuenta1.retirar(cantidad);
                    break;

                case 4:
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextDouble();
                    cuenta2.retirar(cantidad);
                    break;

                case 5:
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextDouble();
                    cuenta1.transferir(cuenta2, cantidad);
                    break;

                case 6:
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextDouble();
                    cuenta2.transferir(cuenta1, cantidad);
                    break;

                case 7:
                    cuenta1.mostrarSaldo();
                    cuenta2.mostrarSaldo();
                    break;

            }

        } while (opcion != 8);

        sc.close();
    }
}