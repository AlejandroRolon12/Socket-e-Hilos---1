import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

// Segundo cliente para Fase 3: mismo comportamiento que ClienteFase3.
public class Cliente2Fase3 {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : 5000;

        try (Socket socket = new Socket(host, puerto);
             DataInputStream input = new DataInputStream(socket.getInputStream());
             DataOutputStream output = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Cliente2 Fase3 conectado a " + host + ":" + puerto);
            boolean salir = false;
            while (!salir) {
                System.out.print("Cliente2 - Mensaje (FIN para salir): ");
                String mensaje = scanner.nextLine();
                output.writeUTF(mensaje);
                if ("FIN".equalsIgnoreCase(mensaje.trim())) {
                    salir = true;
                    System.out.println("Cliente2 Fase3 cerrando...");
                } else {
                    String respuesta = input.readUTF();
                    System.out.println("Servidor responde a Cliente2: " + respuesta);
                }
            }
        } catch (IOException e) {
            System.err.println("Error en Cliente2 Fase3: " + e.getMessage());
        }
    }
}

