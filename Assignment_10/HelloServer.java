// Author: Sujal Neelesh Patil
// Assignment 10 (Part A): TCP Berkeley Socket Primitives - Say Hello (Server)
// Language: Java

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HelloServer {
    public static void main(String[] args) throws Exception {
        // Bind to port 5000 and enter passive listening state
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server waiting on port 5000...");

        // Block until a client connects (Completes TCP 3-Way Handshake)
        Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        // Read client message
        String clientMsg = in.readLine();
        System.out.println("Client says: " + clientMsg);

        // Send reply back to client
        System.out.print("Enter reply to Client (e.g., Hello Client!): ");
        String serverMsg = scanner.nextLine();
        out.println(serverMsg);

        // Close sockets to release port
        socket.close();
        serverSocket.close();
        scanner.close();
    }
}

