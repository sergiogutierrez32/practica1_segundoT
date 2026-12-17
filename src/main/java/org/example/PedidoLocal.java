package org.example;

public class PedidoLocal extends Pedido {
    private int mesa;

    public PedidoLocal(int numero, String cliente, double precio, int mesa) {
        super(numero, cliente, precio);
        if (mesa > 0) {
            this.mesa = mesa;
        } else {
            this.mesa = 1;
        }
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

    public int getMesa() {
        return mesa;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nTipo: Consumir en el establecimiento"
                + "\nMesa: " + mesa;
    }
}
