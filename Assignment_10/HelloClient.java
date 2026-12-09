// Author: Sujal Neelesh Patil
// Assignment 10 (Part A): TCP Berkeley Socket Primitives - Say Hello (Client)
// Language: Java

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HelloClient {
    public static void main(String[] args) throws Exception {
        // Connect to server running on localhost:5000 (Triggers TCP 3-Way Handshake)
        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to Server!");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter message to Server (e.g., Hello Server!): ");
        String clientMsg = scanner.nextLine();

        // Send message to server (PSH, ACK in Wireshark)
        out.println(clientMsg);

        // Read response from server
        String serverMsg = in.readLine();
        System.out.println("Server says: " + serverMsg);

        // Close socket (Triggers TCP 4-Way Handshake FIN, ACK)
        socket.close();
        scanner.close();
    }
}

