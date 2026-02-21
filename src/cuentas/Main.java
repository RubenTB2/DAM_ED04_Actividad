/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package cuentas;

public class Main {

    public static void main(String[] args) {

        CCuenta cuenta1;

        cuenta1 = new CCuenta(
                "Antonio López",
                "1000-2365-85-1230456789",
                2500,
                0
        );

        operativa_cuenta(cuenta1, 500);
    }

    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {

        double saldoActual;

        saldoActual = cuenta1.getSaldo();
        System.out.println("El saldo actual es " + saldoActual);

        try {
            cuenta1.retirar(cantidad);
        } catch (Exception e) {
            System.out.println("Fallo al retirar");
        }

        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);
        } catch (Exception e) {
            System.out.println("Fallo al ingresar");
        }
    }
}