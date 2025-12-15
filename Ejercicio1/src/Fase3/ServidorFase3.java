import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

// Servidor multihilo para Fase 3.
public class ServidorFase3 {
    private static int contadorClientes = 0;

    public static void main(String[] args) {
        int puerto = args.length > 0 ? Integer.parseInt(args[0]) : 5000;
        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("Servidor Fase3 escuchando en puerto " + puerto);
            while (true) {
                Socket socket = server.accept();
                contadorClientes++;
                // Mensaje de identificación solicitado en la Fase 4
                System.out.println("Cliente conectado desde: " + socket.getInetAddress());
                System.out.println("Cliente " + contadorClientes + " se ha conectado.");
                System.out.println("Clientes conectados (total vistos): " + contadorClientes);
                GestorClienteFase3 gestor = new GestorClienteFase3(socket, contadorClientes);
                new Thread(gestor).start();
            }
        } catch (IOException e) {
            System.err.println("Error en Servidor Fase3: " + e.getMessage());
        }
    }
}

