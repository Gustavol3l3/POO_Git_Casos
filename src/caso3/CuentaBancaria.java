package caso3;

import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = Math.max(0, saldoInicial);
    }

    public String getTitular() { return titular; }
    public double getSaldo()   { return saldo; }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a depositar debe ser positivo.");
            return;
        }
        saldo += monto;
        System.out.println("Depósito realizado. Saldo actual: " + saldo);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser positivo.");
            return;
        }
        if (monto > saldo) {
            System.out.println("No puedes retirar más que el saldo. Saldo actual: " + saldo);
            return;
        }
        saldo -= monto;
        System.out.println("Retiro realizado. Saldo actual: " + saldo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Titular de la cuenta: ");
        String titular = sc.nextLine();

        System.out.print("Saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        CuentaBancaria cuenta = new CuentaBancaria(titular, saldoInicial);

        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1) Consultar saldo");
            System.out.println("2) Depositar");
            System.out.println("3) Retirar");
            System.out.println("0) Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Saldo de " + cuenta.getTitular() + ": " + cuenta.getSaldo());
                case 2 -> {
                    System.out.print("Monto a depositar: ");
                    double m = sc.nextDouble();
                    cuenta.depositar(m);
                }
                case 3 -> {
                    System.out.print("Monto a retirar: ");
                    double m = sc.nextDouble();
                    cuenta.retirar(m);
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
