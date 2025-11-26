import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args) {

        String nombreProducto;
        double precioProducto;
        int cantidad;
        final double IMPUESTO = 0.21;
        double dineroCliente;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el nombre del producto: ");
        nombreProducto = scanner.nextLine();

        System.out.println("Ingresa el precio del producto: ");
        precioProducto = scanner.nextDouble();

        System.out.println("Ingresa la cantidad a comprar: ");
        cantidad = scanner.nextInt();

        System.out.println("Cuanto dinero trae el cliente?: ");
        dineroCliente = scanner.nextDouble();

        double subtotal = precioProducto * cantidad;
        double totalAPagar = subtotal + (subtotal * IMPUESTO);

        int totalRedondeado = (int) totalAPagar;

        boolean puedeComprar = dineroCliente >= totalAPagar;

        System.out.println("\n----- TICKET DE COMPRA -----");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio unitario: " + precioProducto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Impuesto aplicado: " + IMPUESTO);
        System.out.println("Total a pagar (con decimales): " + totalAPagar);
        System.out.println("Total redondeado: " + totalRedondeado);
        System.out.println("Dinero del cliente: " + dineroCliente);
        System.out.println("Compra aprobada?: " + puedeComprar);

        scanner.close();
    }
}
