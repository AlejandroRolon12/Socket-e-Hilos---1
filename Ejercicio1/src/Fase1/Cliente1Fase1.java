import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

// Cliente 1 para Fase 1: se conecta y envía un saludo.
public class Cliente1Fase1 {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : 5000;
        try (Socket socket = new Socket(host, puerto);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             DataInputStream in = new DataInputStream(socket.getInputStream())) {
            System.out.println("Cliente 1 conectado. Enviando saludo...");
            out.writeUTF("Hola desde Cliente 1");

            // Lee confirmación del servidor
            String respuesta = in.readUTF();
            System.out.println("Servidor responde: " + respuesta);
        } catch (IOException e) {
            System.err.println("Error en Cliente 1 Fase1: " + e.getMessage());
        }
    }
}

