import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ClienteOperaciones {
    public static void main(String[] args) {
        String host = "LocalHost";
        int puerto = 5000;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cliente corriendo…");

        try (Socket socket = new Socket(host, puerto)) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            // Mostrar menú enviado por el servidor
            String linea;
            while (!(linea = entrada.readLine()).equals("FIN_MENU")) {
                System.out.println(linea);
            }

            // Pedir opción
            System.out.print("Opción (1-5): ");
            String opcion = scanner.nextLine();
            salida.println(opcion);

            // Si la opción no es válida
            linea = entrada.readLine();
            if (linea.startsWith("Opción inválida")) {
                System.out.println(linea);
                return;
            }

            if (opcion.equals("1")) {
                // SUMA
                System.out.println(linea); // Mensaje del servidor: ¿Cuántos números desea enviar para que se sumen?
                int cantidad = scanner.nextInt();
                salida.println(cantidad);
                scanner.nextLine(); // Consumir salto de línea residual

                for (int i = 0; i < cantidad; i++) {
                    String msg = entrada.readLine();  // Recibe: "Ingrese el número i:"
                    System.out.println(msg);
                    double num = scanner.nextDouble();
                    salida.println(num);
                    scanner.nextLine(); // Consumir salto de línea residual
                }

            } else if (opcion.equals("5")) {
                // Potencia
                System.out.println(linea); 
                double base = scanner.nextDouble();
                salida.println(base);
                scanner.nextLine(); // Consumir salto de línea residual

                String msg = entrada.readLine();
                System.out.println(msg);
                double exponente = scanner.nextDouble();
                salida.println(exponente);
                scanner.nextLine(); // Consumir salto de línea residual

            } else {
                // Otras operaciones: seno, coseno, raíz cuadrada
                System.out.println(linea);
                double num = scanner.nextDouble();
                salida.println(num);
                scanner.nextLine(); // Consumir salto de línea residual
            }

            // Mostrar resultado final
            System.out.println(entrada.readLine());

        } catch (IOException e) {
            System.err.println("No se pudo conectar al servidor: " + e.getMessage());
        }
    }   
}