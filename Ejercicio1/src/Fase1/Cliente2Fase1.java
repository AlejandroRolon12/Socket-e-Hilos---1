import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

// Cliente 2 para Fase 1: intenta conectar durante el bloqueo del servidor.
public class Cliente2Fase1 {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : 5000;
        try (Socket socket = new Socket(host, puerto);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {
            System.out.println("Cliente 2 intentando conectar durante el bloqueo...");
            out.writeUTF("Hola desde Cliente 2");
        } catch (IOException e) {
            System.err.println("Cliente 2 no pudo ser atendido (esperable en Fase 1): " + e.getMessage());
        }
    }
}

