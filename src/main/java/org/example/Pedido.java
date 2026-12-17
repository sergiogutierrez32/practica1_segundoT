package org.example;

public class Pedido {
    private int numero;
    private String cliente;
    protected double precio;
    protected boolean pagado;

    public Pedido(int numero, String cliente, double precio) {
        this.numero = numero;
        this.cliente = cliente;
        this.precio = precio;
        this.pagado = false;
    }

    public double calcularTotal() {
        return precio;
    }

    public void pagar() {
        if (pagado) {
            System.out.println("Error: El pedido ya está pagado.");
        } else if (calcularTotal() <= 0) {
            System.out.println("Error: El importe debe ser positivo.");
        } else {
            pagado = true;
            System.out.println("Pedido pagado correctamente.");
        }
    }

    public void cambiarCliente(String nuevoCliente) {
        if (nuevoCliente == null || nuevoCliente.equals("")) {
            System.out.println("Error: El nombre no puede estar vacío.");
        } else {
            cliente = nuevoCliente;
            System.out.println("Cliente cambiado correctamente.");
        }
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean getPagado() {
        return pagado;
    }

    @Override
    public String toString() {
        return "Número de pedido: " + numero
                + "\nCliente: " + cliente
                + "\nPrecio: " + precio + " euros"
                + "\nTotal: " + calcularTotal() + " euros"
                + "\nPagado: " + pagado;
    }

    // Método principal para probar las tres clases.
    public static void main(String[] args) {
        PedidoLocal local = new PedidoLocal(101, "Pedro", 8.50, 4);
        PedidoDomicilio domicilio = new PedidoDomicilio(
                102, "Ana", 12.00, "Calle Mayor 15", 2.50);

        System.out.println("=== PEDIDO EN CAFETERÍA ===");
        System.out.println(local);
        local.pagar();

        System.out.println();
        System.out.println("=== PEDIDO A DOMICILIO ===");
        System.out.println(domicilio);
        domicilio.pagar();

        System.out.println();
        // Esta operación debe mostrar un error porque ya está pagado.
        domicilio.pagar();
    }
}
