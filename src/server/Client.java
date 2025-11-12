/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author Iván
 */
public class Client {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        try {
            // Creamos un socket y conectandose al puerto que ese
            // servidor está escuchando
            Socket sock = new Socket("10.10.21.14", 6013);

            // Recibe los datos del servidor
            InputStream in = sock.getInputStream();

            // Leer el texto de una secuencia de entrada como
            // un archivo o una entrada del tipo inputstream
            // almacenamiento de un búfer
            BufferedReader bin = new BufferedReader(new InputStreamReader(in));

            // Lee el dato desde el socket
            String line;
            while ((line = bin.readLine()) != null) {
                System.out.println(line);
            }

            // Cerramos la conexión
            // escuchar para detectar conexiones
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
