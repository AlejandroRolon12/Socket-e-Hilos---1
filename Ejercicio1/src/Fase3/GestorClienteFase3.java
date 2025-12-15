import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;

// Hilo por cliente para Fase 3: conversación en bucle, FIN y desconexión abrupta.
public class GestorClienteFase3 implements Runnable {
    private final Socket socket;
    private final int idCliente;

    public GestorClienteFase3(Socket socket, int idCliente) {
        this.socket = socket;
        this.idCliente = idCliente;
    }

    @Override
    public void run() {
        try (Socket cliente = socket;
             DataInputStream input = new DataInputStream(cliente.getInputStream());
             DataOutputStream output = new DataOutputStream(cliente.getOutputStream())) {

            System.out.println("Atendiendo a cliente " + idCliente + " (" + cliente.getInetAddress() + ")");
            boolean salir = false;
            while (!salir) {
                String mensaje;
                try {
                    mensaje = input.readUTF();
                } catch (EOFException | SocketException e) {
                    // Mensaje elegante para desconexión abrupta (Fase 4)
                    System.out.println("El cliente se ha desconectado inesperadamente (cliente " + idCliente + ", IP " + cliente.getInetAddress() + ")");
                    break;
                }

                if ("FIN".equalsIgnoreCase(mensaje.trim())) {
                    output.writeUTF("Conexion cerrada. Hasta pronto.");
                    salir = true;
                } else {
                    System.out.println("Cliente " + idCliente + " ha escrito: " + mensaje);

                    // Respuesta de acuse de recibo (sin lógica extra)
                    String respuesta = "Gestor ha visto tu mensaje, Cliente " + idCliente + ": \"" + mensaje + "\"";
                    output.writeUTF(respuesta);

                    System.out.println("Gestor respondió al cliente " + idCliente + ": " + respuesta);
                }
            }
        } catch (IOException e) {
            System.err.println("Error gestionando cliente: " + e.getMessage());
        }
    }
}

