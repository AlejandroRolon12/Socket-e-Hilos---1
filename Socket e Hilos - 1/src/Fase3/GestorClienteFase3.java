package Fase3;

import java.io.*;
import java.net.*;

public class GestorClienteFase3 implements Runnable {

    // Socket exclusivo para este cliente
    private Socket socket;

    // Constructor que recibe el socket creado por el servidor
    public GestorClienteFase3(Socket socket) {
        this.socket = socket;
    }

    // Método que se ejecuta cuando arranca el hilo
    @Override
    public void run() {

        try (
                // Streams asociados SOLO a este cliente
                DataInputStream in = new DataInputStream(socket.getInputStream());
                DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        ) {

            boolean salir = false;

            // Bucle de conversación independiente por cliente
            while (!salir) {

                // Se recibe el mensaje del cliente
                String mensaje = in.readUTF();
                System.out.println("Cliente " + socket.getInetAddress() + ": " + mensaje);

                // Si el cliente quiere terminar
                if (mensaje.equalsIgnoreCase("FIN")) {
                    salir = true;
                    out.writeUTF("Conexión cerrada");
                } else {
                    // Respuesta normal del servidor
                    out.writeUTF("Servidor responde: " + mensaje);
                }
            }

        } catch (EOFException | SocketException e) {
            // El cliente se ha desconectado sin avisar
            System.out.println("Cliente desconectado inesperadamente: " + socket.getInetAddress());

        } catch (IOException e) {
            e.printStackTrace();

        } finally {
            // Cierre seguro del socket
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
