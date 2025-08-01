import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorOperaciones {
    public static void main(String[] args) throws IOException {
        int puerto = 5000;

        ServerSocket serverSocket = new ServerSocket(puerto);
        System.out.println("Servidor corriendo en el puerto " + puerto);

        while (true) {
            Socket cliente = serverSocket.accept();
            // Ya no imprimimos la IP del cliente
            // System.out.println("Cliente conectado desde " + cliente.getInetAddress());

            BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

            // Mandando menú
            System.out.println("Mandando menú...");
            salida.println("=== MENÚ DE OPERACIONES ===");
            salida.println("1. Suma de números");
            salida.println("2. Seno de un número");
            salida.println("3. Coseno de un número");
            salida.println("4. Raíz cuadrada de un número");
            salida.println("5. Elevar base a una potencia");
            salida.println("FIN_MENU");

            // Recibir opción
            System.out.println("Recibiendo opción elegida...");
            String opcion = entrada.readLine();
            System.out.println("La opción elegida es: " + opcion);

            // Validar opción
            if (!opcion.matches("[1-5]")) {
                System.out.println("Opción inválida recibida.");
                salida.println("Opción inválida. Debe ser del 1 al 5.");
                cliente.close();
                continue;
            }

            double resultado = 0;

            switch (opcion) {
                case "1": // suma de N números
                    salida.println("¿Cuántos números desea enviar para que se sumen?");
                    int cantidad = Integer.parseInt(entrada.readLine());
                    System.out.println("Recibiendo " + cantidad + " números...");

                    ArrayList<Double> numeros = new ArrayList<>();
                    for (int i = 0; i < cantidad; i++) {
                        salida.println("Ingrese el número " + (i + 1) + ":");
                        double num = Double.parseDouble(entrada.readLine());
                        numeros.add(num);
                        System.out.println("Número recibido: " + num);
                    }

                    // Calcular la suma
                    double suma = 0;
                    for (double n : numeros) suma += n;
                    resultado = suma;
                    break;

                case "2": // seno
                    salida.println("Ingrese un número:");
                    double numSeno = Double.parseDouble(entrada.readLine());
                    resultado = Math.sin(numSeno);
                    break;

                case "3": // coseno
                    salida.println("Ingrese un número:");
                    double numCos = Double.parseDouble(entrada.readLine());
                    resultado = Math.cos(numCos);
                    break;

                case "4": // raíz cuadrada
                    salida.println("Ingrese un número:");
                    double numRaiz = Double.parseDouble(entrada.readLine());
                    if (numRaiz < 0) {
                        salida.println("Error: El número debe ser positivo.");
                        cliente.close();
                        continue;
                    }
                    resultado = Math.sqrt(numRaiz);
                    break;

                case "5": // potencia
                    salida.println("Ingrese la base:");
                    double base = Double.parseDouble(entrada.readLine());
                    salida.println("Ingrese el exponente:");
                    double exponente = Double.parseDouble(entrada.readLine());
                    resultado = Math.pow(base, exponente);
                    break;
            }

            // Enviar resultado
            salida.println("Resultado: " + resultado);
            System.out.println("Resultado enviado: " + resultado);

            cliente.close();
            System.out.println("Conexión con cliente cerrada.\n");
        }
    }
}