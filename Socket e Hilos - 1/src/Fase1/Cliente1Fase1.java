package Fase1;

import java.io.*;
import java.net.*;

public class Cliente1Fase1 {

    public static void main(String[] args) {
        try {
            // El cliente se conecta al servidor
            Socket socket = new Socket("localhost", 5000);

            // Stream para enviar datos al servidor
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Se envía un mensaje
            out.writeUTF("Hola servidor");

            // Se cierra la conexión
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}