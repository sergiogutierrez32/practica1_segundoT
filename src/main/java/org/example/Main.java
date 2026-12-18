package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("dime que opcion quieres usar");
        System.out.println("1. Pedido para consumir en el local");
        System.out.println("2. Pedido a domicilio");
        System.out.println("Elige una opcion: ");
        int opcion = teclado.nextInt();

        System.out.println("Numero de pedido: ");
        int numero = teclado.nextInt();
        teclado.nextLine();

        System.out.println("Nombre del cliente: ");
        String cliente = teclado.nextLine();

        System.out.println("El precio del pedido es:  ");
        double precio = teclado.nextDouble();

        Pedido pedido;

        if (opcion == 1) {

            System.out.print("Numero de mesa: ");
            int mesa = teclado.nextInt();
            teclado.nextLine();

            System.out.print("Nombre de la sala: ");
            String nombreSala = teclado.nextLine();

            pedido = new PedidoLocal(
                    numero, cliente, precio, mesa, nombreSala);

        } else if (opcion == 2) {

            System.out.print("Direccion de entrega: ");
            String direccion = teclado.nextLine();

            System.out.print("Coste del envio: ");
            double costeEnvio = teclado.nextDouble();

            pedido = new PedidoDomicilio(
                    numero, cliente, precio, direccion, costeEnvio);

        } else {

            System.out.println("Opcion no valida.");
            teclado.close();
            return;
        }
        System.out.print("\n¿Quieres pagar el pedido? (s/n): ");
        String respuesta = teclado.next();

        if (respuesta.equalsIgnoreCase("s")) {
            pedido.pagar();
        } else {
            System.out.println("Pedido pendiente de pago.");
        }
    }
}