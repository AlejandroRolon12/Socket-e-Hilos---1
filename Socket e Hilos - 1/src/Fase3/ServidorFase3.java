package Fase3;

import java.net.ServerSocket;
import java.net.Socket;

public class ServidorFase3 {

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {

            System.out.println("Servidor multihilo iniciado...");

            // El servidor permanece siempre activo
            while (true) {

                // Espera una nueva conexión de un cliente
                Socket socket = server.accept();
                System.out.println("Cliente conectado desde: " + socket.getInetAddress());

                // Se crea un gestor para ese cliente (Runnable)
                GestorClienteFase3 gestor = new GestorClienteFase3(socket);

                // Se crea y arranca un hilo independiente
                Thread hilo = new Thread(gestor);
                hilo.start();

                // El servidor vuelve inmediatamente a aceptar conexiones
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
