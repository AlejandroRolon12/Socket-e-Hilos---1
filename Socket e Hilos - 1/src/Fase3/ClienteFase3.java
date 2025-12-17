package Fase3;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteFase3 {

    public static void main(String[] args) {
        try {
            // El cliente se conecta al servidor multihilo
            Socket socket = new Socket("localhost", 5000);

            // Stream para recibir mensajes del servidor
            DataInputStream in = new DataInputStream(socket.getInputStream());

            // Stream para enviar mensajes al servidor
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Scanner para leer por teclado
            Scanner sc = new Scanner(System.in);
            boolean salir = false;

            // Bucle de comunicación con el servidor
            while (!salir) {

                // El usuario escribe un mensaje
                String mensaje = sc.nextLine();

                // El mensaje se envía al servidor
                out.writeUTF(mensaje);

                // Se recibe la respuesta del servidor
                String respuesta = in.readUTF();
                System.out.println("Servidor: " + respuesta);

                // Si se escribe FIN, se termina la comunicación
                if (mensaje.equalsIgnoreCase("FIN")) {
                    salir = true;
                }
            }

            // Se cierra el socket al finalizar
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
