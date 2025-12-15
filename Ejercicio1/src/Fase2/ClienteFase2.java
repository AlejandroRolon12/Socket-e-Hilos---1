import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

// Cliente para Fase 2: bucle de mensajes, cierra con FIN.
public class ClienteFase2 {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : 5000;

        try (Socket socket = new Socket(host, puerto);
             DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Cliente Fase2 conectado a " + host + ":" + puerto);
            boolean salir = false;
            while (!salir) {
                System.out.print("Mensaje (FIN para salir): ");
                String mensaje = scanner.nextLine();
                out.writeUTF(mensaje);
                if ("FIN".equalsIgnoreCase(mensaje.trim())) {
                    salir = true;
                    System.out.println("Cerrando cliente Fase2...");
                } else {
                    String respuesta = in.readUTF();
                    System.out.println("Servidor confirma: " + respuesta);
                }
            }
        } catch (IOException e) {
            System.err.println("Error en Cliente Fase2: " + e.getMessage());
        }
    }
}

