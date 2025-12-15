import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

// Cliente para Fase 3: funciona con el servidor multihilo.
public class ClienteFase3 {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : 5000;

        try (Socket socket = new Socket(host, puerto);
             DataInputStream input = new DataInputStream(socket.getInputStream());
             DataOutputStream output = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Cliente Fase3 conectado a " + host + ":" + puerto);
            boolean salir = false;
            while (!salir) {
                System.out.print("Mensaje (FIN para salir): ");
                String mensaje = scanner.nextLine();
                output.writeUTF(mensaje);
                if ("FIN".equalsIgnoreCase(mensaje.trim())) {
                    salir = true;
                    System.out.println("Cerrando cliente Fase3...");
                } else {
                    String respuesta = input.readUTF();
                    System.out.println("Servidor responde: " + respuesta);
                }
            }
        } catch (IOException e) {
            System.err.println("Error en Cliente Fase3: " + e.getMessage());
        }
    }
}

