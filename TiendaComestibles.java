
import java.util.Scanner;

public class TiendaComestibles {

    enum Producto {  // Definición del enum
        PAN(50),
        LECHE(70),
        AZUCAR(80),
        ARROZ(90),
        FIDEOS(60);

        private double precio; // Atributo del enum
    
        Producto(double precio) {  // Constructor del enum
            this.precio = precio;
        }

        public double getPrecio() {  // Método para obtener el precio
            return precio;
        }

    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);  // Creo el scanner
        boolean continuar = true;  // Controla el bucle para mostrar los productos
        Producto productoSeleccionado = null;  // Inicializa la variable para almacenar el producto seleccionado
        double totalCompra = 0; // Variable para acumular el total de la compra

        System.out.println("=== Bienvenido al Sistema de Tienda ===");

        while (continuar) {  // este bucle muestra los productos disponibles
            
            System.out.println("Productos disponibles:");
            for (Producto p : Producto.values()) {  // el for queda adentro del while para que se muestre siempre
                System.out.println("- " + p + " ($" + p.getPrecio() + ")");  // Muestra cada producto con su precio
            }

            while (productoSeleccionado == null) {  // Bucle para validar el producto ingresado
                System.out.print("\nIngrese el producto que desea comprar: ");
                String entrada = scanner.nextLine().toUpperCase();
                
                try {  // se usa try-catch para manejar entradas inválidas
                    productoSeleccionado = Producto.valueOf(entrada);
                } catch (IllegalArgumentException e) {
                    System.out.println("Producto no válido. Intente nuevamente.");
                }
            } 

            System.out.print("Ingrese la cantidad que desea comprar: "); 
            int cantidad = scanner.nextInt();  // lee la cantidad ingresada
            scanner.nextLine(); // limpiar buffer

            double total = productoSeleccionado.getPrecio() * cantidad;  // calcula el total a pagar
            totalCompra += total; // acumula el total de la compra

            System.out.println("\nProducto: " + productoSeleccionado); // Muestra el resumen de la compra
            System.out.println("Precio unitario: $" + productoSeleccionado.getPrecio());  // Muestra el precio unitario
            System.out.println("Cantidad: " + cantidad);  // Muestra la cantidad
            System.out.println("Total parcial: $" + total);  // Muestra el total a pagar

            System.out.println("\n¿Desea realizar otra compra? (S/N): ");
            String respuesta = scanner.nextLine().toUpperCase();


            productoSeleccionado = null;  // Reinicia la selección del producto para la próxima iteración
           

            // Mostrar el resumen final si el usuario decide no continuar
            if (respuesta.equals("N")) { // si la respuesta es No
                continuar = false; // termina el bucle
                
            } else if (!respuesta.equals("S")) { // si la respuesta no es S ni N
                continuar = false;
            }

        }
        
        System.out.println("\nTotal final de sus compras: $" + totalCompra);
        System.out.println("\n¡Gracias por su compra!");

        scanner.close();

    }
}





