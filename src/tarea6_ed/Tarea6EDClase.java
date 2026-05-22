package tarea6_ed;

public class Tarea6EDClase {

    private static final int LIMITE_PRODUCTOS_DESCUENTO = 3;
    private static final double DESCUENTO_CANTIDAD = 5;
    private static final double PORCENTAJE_DESCUENTO_CON_PRODUCTOS = 0.8;
    private static final double PORCENTAJE_DESCUENTO_SIN_PRODUCTOS = 0.95;

    public void aplicarDescuento(double precioProducto, int numProductos) {
        double total;

        if (numProductos > LIMITE_PRODUCTOS_DESCUENTO) {
            precioProducto -= DESCUENTO_CANTIDAD;
        }

        if (numProductos != 0) {
            total = precioProducto * PORCENTAJE_DESCUENTO_CON_PRODUCTOS;
            mostrarTotal(total);
        } else {
            total = precioProducto * PORCENTAJE_DESCUENTO_SIN_PRODUCTOS;
            mostrarTotal(total);
        }
    }

    private void mostrarTotal(double total) {
        System.out.println("El total a pagar es:" + total);
        System.out.println("Enviado");
    }
}