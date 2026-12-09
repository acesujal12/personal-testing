// Author: Sujal Neelesh Patil
// Assignment 10 (Part B): TCP Berkeley Socket Primitives - File Transfer (Server)
// Language: Java

import java.io.*;
import java.net.*;

public class TCPFileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(5000);
        Socket socket = serverSocket.accept();

        DataInputStream in = new DataInputStream(socket.getInputStream());

        FileOutputStream fout = new FileOutputStream("received.txt");

        int ch;

        while((ch = in.read()) != -1){
            fout.write(ch);
        }
        fout.close();
        in.close();
        System.out.println("File Received Successfully!");

        socket.close();
        serverSocket.close();
    }
}

