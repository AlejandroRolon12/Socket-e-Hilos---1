import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

// Fase 2: conversación fluida 1 a 1, termina con FIN.
public class ServidorFase2 {
    public static void main(String[] args) {
        int puerto = args.length > 0 ? Integer.parseInt(args[0]) : 5000;
        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("Servidor Fase2 escuchando en puerto " + puerto);
            Socket socket = server.accept();
            System.out.println("Cliente conectado en Fase 2");

            try (DataInputStream in = new DataInputStream(socket.getInputStream());
                 DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {
                boolean salir = false;
                while (!salir) {
                    String mensaje = in.readUTF();
                    System.out.println("Cliente ha escrito: " + mensaje);
                    if ("FIN".equalsIgnoreCase(mensaje.trim())) {
                        out.writeUTF("Conexion cerrada. Hasta pronto.");
                        salir = true;
                    } else {
                        out.writeUTF("Servidor ha recibido: " + mensaje);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error en Servidor Fase2: " + e.getMessage());
        }
    }
}

