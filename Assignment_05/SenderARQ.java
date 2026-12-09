// Author: Sujal Neelesh Patil
// Assignment 5: One-Bit Sliding Window ARQ (Stop-and-Wait) - Sender
// Language: Java

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SenderARQ {
    public static void main(String[] args) throws Exception {
        // Connect to the Receiver via TCP Socket on localhost:3333
        Socket socket = new Socket("localhost", 3333);
        // Set timeout to 6000ms (6 seconds) for detecting lost frames or ACKs
        socket.setSoTimeout(6000);
        System.out.println("Stop-and-Wait ARQ Sender (TCP) Started. Connected to Receiver.");

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        Scanner scanner = new Scanner(System.in);

        int seq = 0; // 1-bit sequence number (Strictly 0 or 1)

        while (true) {
            System.out.print("\nPress Enter to transmit Frame " + seq + " (or type 'exit' to quit): ");
            String prompt = scanner.nextLine();
            if (prompt.equalsIgnoreCase("exit")) {
                break;
            }

            boolean ackReceived = false;

            // Retransmit loop: runs until an expected ACK is received
            while (!ackReceived) {
                String message = "Frame:" + seq;
                out.println(message); // Send over TCP socket
                System.out.println("[->] Sent Frame " + seq);

                try {
                    // Block waiting for ACK; throws SocketTimeoutException after 6 seconds
                    String ack = in.readLine();
                    if (ack == null) {
                        System.out.println("[!] Connection closed by receiver.");
                        return;
                    }

                    System.out.println("[<-] Received: " + ack);

                    // Receiver sends ACK for the NEXT expected sequence number (1 - seq)
                    int expectedAck = 1 - seq;
                    if (ack.equals("ACK:" + expectedAck)) {
                        System.out.println("[+] Transmission successful. Moving to next frame.");
                        seq = expectedAck; // Toggle sequence bit (0 -> 1 or 1 -> 0)
                        ackReceived = true;
                    } else {
                        System.out.println("[-] Incorrect ACK received. Waiting for timeout...");
                    }
                } catch (SocketTimeoutException e) {
                    System.out.println("[!] Timeout! Retransmitting Frame " + seq + "...");
                }
            }
        }

        socket.close();
        scanner.close();
        System.out.println("Sender stopped.");
    }
}

