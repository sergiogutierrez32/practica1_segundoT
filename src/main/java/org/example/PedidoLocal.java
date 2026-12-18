package org.example;

public class PedidoLocal extends Pedido {
    private int mesa;
    private String nombreSala;

    public PedidoLocal(int numero, String cliente, double precio,
                       int mesa, String nombreSala) {

        super(numero, cliente, precio);

        if (mesa > 0) {
            this.mesa = mesa;
        } else {
            this.mesa = 1;
        }
        this.nombreSala = nombreSala;
    }

    public void cambiarMesa(int nuevaMesa) {
        if (pagado) {
            System.out.println("Error: No se puede cambiar la mesa de un pedido pagado.");
        } else if (nuevaMesa <= 0) {
            System.out.println("Error: El número de mesa debe ser positivo.");
        } else {
            mesa = nuevaMesa;
            System.out.println("Mesa cambiada correctamente.");
        }
    }
    public void cambiarSala(String nuevaSala) {
        if (nuevaSala != null && !nuevaSala.equals("")) {
            nombreSala = nuevaSala;
            System.out.println("Sala cambiada correctamente.");
        } else {
            System.out.println("Error: Nombre de sala no válido.");
        }
    }
    public int getMesa() {
        return mesa;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nTipo: Consumir en el establecimiento"
                + "\nMesa: " + mesa
                + "\nSala: " + nombreSala;
    }
    public void mostrarDatosLocal() {
        System.out.println("Mesa: " + mesa);
        System.out.println("Sala: " + nombreSala);
    }
}
