package Fase2;

import java.io.*;
import java.net.*;

public class ServidorFase2 {

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {

            System.out.println("Servidor iniciado...");

            // Espera a un único cliente
            Socket socket = server.accept();
            System.out.println("Cliente conectado");

            // Streams de entrada y salida
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            boolean salir = false;

            // Bucle de conversación continua
            while (!salir) {

                // El servidor lee el mensaje del cliente
                String mensaje = in.readUTF();
                System.out.println("Cliente: " + mensaje);

                // Si el cliente escribe FIN se termina la conversación
                if (mensaje.equalsIgnoreCase("FIN")) {
                    salir = true;
                    out.writeUTF("Conexión cerrada");
                } else {
                    // Respuesta normal del servidor
                    out.writeUTF("Servidor recibe: " + mensaje);
                }
            }

            // Se cierra el socket
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
