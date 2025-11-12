/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Iván
 */
public class Server {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // Se crea un objeto server socket que especifica
            // que se pondrá a la escucha en el puerto 6013
            ServerSocket sock = new ServerSocket(6013);

            // Escuchar para detectar conexiones
            // Si la condición que le sigue es verdadera entonces
            // Sigue iterando
            while (true) {

                // El servidor se bloquea en el método accept()
                // esperando a que un cliente solicite una conexión
                // cuando se recibe una solicitud accept() devuelve un
                // socket que el servidor puede usar para comunicarse
                // con el cliente
                Socket client = sock.accept();

                // El servidor crea un obketo PrintWriter
                // que se usará para comunicarse con el cliente
                // mediante este objeto del servidor escribirá en el
                // socket mediante los métodos print o println
                // stream es un secuencia de datos
                PrintWriter pout = new PrintWriter(client.getOutputStream(), true);

                // Escribir la fecha en el socket
                pout.println(new java.util.Date().toString() + " - Campus Jalpa - " + "Iván H");

                // Cerrar el socet de la conexión con el cliente y reaundar
                // la escucha para detectar conexiones
                client.close();

            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
