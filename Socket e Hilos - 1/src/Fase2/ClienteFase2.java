package Fase2;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteFase2 {

    public static void main(String[] args) {
        try {
            // El cliente se conecta al servidor
            Socket socket = new Socket("localhost", 5000);

            // Streams para enviar y recibir mensajes
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            Scanner sc = new Scanner(System.in);
            boolean salir = false;

            // Bucle para enviar mensajes hasta escribir FIN
            while (!salir) {

                // El usuario escribe por teclado
                String mensaje = sc.nextLine();

                // Se envía el mensaje al servidor
                out.writeUTF(mensaje);

                // Se recibe la respuesta del servidor
                String respuesta = in.readUTF();
                System.out.println("Servidor: " + respuesta);

                // Condición de salida
                if (mensaje.equalsIgnoreCase("FIN")) {
                    salir = true;
                }
            }

            // Se cierra la conexión
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
