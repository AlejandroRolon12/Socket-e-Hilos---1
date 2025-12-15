import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

// Fase 1: muestra bloqueo. Acepta un cliente y duerme 15s; el cliente 2 no entra en ese tiempo.
public class ServidorFase1 {
    public static void main(String[] args) {
        int puerto = args.length > 0 ? Integer.parseInt(args[0]) : 5000;
        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("Servidor Fase1 escuchando en puerto " + puerto);
            System.out.println("Esperando cliente 1 (se dormirá 15s tras conectar)...");

            Socket socket = server.accept();
            System.out.println("Cliente 1 conectado (bloqueo de 15s)...");

            try (var out = new java.io.DataOutputStream(socket.getOutputStream())) {
                out.writeUTF("Cliente 1 aceptado. El servidor dormirá 15 segundos.");
                out.flush();
            }

            try {
                Thread.sleep(15000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Fin Fase 1: el cliente 2 no pudo ser atendido durante el bloqueo.");
            socket.close();
        } catch (IOException e) {
            System.err.println("Error en Servidor Fase1: " + e.getMessage());
        }
    }
}

