package org.example;

public class PedidoDomicilio extends Pedido {
    private String direccion;
    private double costeEnvio;

    public PedidoDomicilio(int numero, String cliente, double precio,
                           String direccion, double costeEnvio) {
        super(numero, cliente, precio);
        this.direccion = direccion;

        if (costeEnvio >= 0) {
            this.costeEnvio = costeEnvio;
        } else {
            this.costeEnvio = 0;
        }
    }

    @Override
    public double calcularTotal() {
        return precio + costeEnvio;
    }

    public void cambiarDireccion(String nuevaDireccion) {
        if (pagado) {
            System.out.println("Error: No se puede cambiar la dirección de un pedido pagado.");
        } else if (nuevaDireccion == null || nuevaDireccion.equals("")) {
            System.out.println("Error: La dirección no puede estar vacía.");
        } else {
            direccion = nuevaDireccion;
            System.out.println("Dirección cambiada correctamente.");
        }
    }

    public String getDireccion() {
        return direccion;
    }

    public double getCosteEnvio() {
        return costeEnvio;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nTipo: A domicilio"
                + "\nDirección: " + direccion
                + "\nCoste de envío: " + costeEnvio + " euros";
    }
}
