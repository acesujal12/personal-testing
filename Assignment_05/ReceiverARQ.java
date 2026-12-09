// Author: Sujal Neelesh Patil
// Assignment 5: One-Bit Sliding Window ARQ (Stop-and-Wait) - Receiver
// Language: Java

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ReceiverARQ {
    public static void main(String[] args) throws Exception {
        // Open TCP Server Socket on port 3333
        ServerSocket serverSocket = new ServerSocket(3333);
        System.out.println("Stop-and-Wait ARQ Receiver (TCP) Started. Waiting for sender on port 3333...");

        Socket socket = serverSocket.accept();
        System.out.println("[+] Sender connected from " + socket.getRemoteSocketAddress());

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        int expectedSeq = 0; // The frame sequence number receiver expects (0 or 1)

        while (true) {
            String data = in.readLine();
            if (data == null) {
                System.out.println("[!] Sender disconnected. Closing receiver.");
                break;
            }

            String[] parts = data.split(":");
            if (parts.length == 2 && parts[0].equals("Frame")) {
                int receivedSeq = Integer.parseInt(parts[1].trim());
                System.out.println("\n[<-] Arrived: Frame " + receivedSeq);

                // Manual Flow Control for Lab Demonstration:
                // Allows user to simulate dropped packets to trigger sender timeout
                System.out.print("Action [1 = Accept & Send ACK, 0 = Drop Data (Simulate Loss)]: ");
                int action = scanner.nextInt();

                if (action == 0) {
                    // Do nothing: skip sending ACK, sender timer expires
                    System.out.println("[!] Manually Dropped Frame " + receivedSeq + " (Simulating packet loss)");
                    continue;
                }

                if (action == 1) {
                    if (receivedSeq == expectedSeq) {
                        System.out.println("[+] Valid Frame " + receivedSeq + " accepted.");
                        expectedSeq = 1 - expectedSeq; // Toggle expected sequence bit
                    } else {
                        // Duplicate frame detected: don't deliver duplicate to application
                        System.out.println("[-] Duplicate Frame " + receivedSeq + " detected! Discarding payload.");
                    }

                    // Always send ACK for the sequence number expected NEXT
                    String ackMsg = "ACK:" + expectedSeq;
                    out.println(ackMsg);
                    System.out.println("[->] Sent " + ackMsg);
                }
            }
        }

        socket.close();
        serverSocket.close();
        scanner.close();
    }
}

