package Fase1;

import java.io.*;
import java.net.*;

public class ServidorFase1 {

    public static void main(String[] args) {
        try {
            // Se crea el servidor en el puerto 5000
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Servidor iniciado...");

            // El servidor espera a que un cliente se conecte
            // Esta línea es BLOQUEANTE
            Socket socket = server.accept();
            System.out.println("Cliente conectado");

            // Simulamos que el servidor está ocupado haciendo otra tarea
            // Mientras duerme, NO puede aceptar más clientes
            Thread.sleep(15000);

            // Streams para comunicarse con el cliente
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // El servidor recibe un mensaje
            String mensaje = in.readUTF();
            System.out.println("Cliente dice: " + mensaje);

            // El servidor responde
            out.writeUTF("Mensaje recibido");

            // Se cierran los recursos
            socket.close();
            server.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}