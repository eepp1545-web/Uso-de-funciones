import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el precio del producto: ");
                    double precio = sc.nextDouble();
                    agregarProducto(carrito, precio);
                    break;
                case 3:
                    pagar(carrito, sc);
                    break;
                case 4:
                    salir = true;
                    System.out.println("Gracias por usar el sistema.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }

    // Muestra las opciones del menú
    static void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Lee la opción elegida por el usuario
    static int leerOpcion(Scanner sc) {
        return sc.nextInt();
    }

    // Agrega un producto al carrito
    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado: $" + precio);
    }

    // Calcula el total con impuesto
    static double total(double base, double imp) {
        return base + (base * imp);
    }

    // Confirma la compra con un correo
    static void confirmarCompra(String correo, double total) {
        System.out.println("\n--- REPORTE DE COMPRA ---");
        System.out.println("Correo de confirmación: " + correo);
        System.out.println("Total pagado: $" + total);
        System.out.println("Gracias por su compra.");
    }

    // Realiza el pago
    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos antes de pagar.");
            return;
        }

        double suma = 0;
        for (double precio : carrito) {
            suma += precio;
        }

        double totalConImpuesto = total(suma, 0.15); // 15% de IVA, por ejemplo
        System.out.println("Subtotal: $" + suma);
        System.out.println("Total con IVA (15%): $" + totalConImpuesto);

        System.out.print("Ingrese su correo para confirmar la compra: ");
        String correo = sc.next();

        confirmarCompra(correo, totalConImpuesto);

        carrito.clear(); // Vaciar carrito después del pago
    }
}
