
import java.util.Scanner;

public class WiresharkAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int packet[] = new int[10000];
        int count = 0;

        System.out.println("Paste Hex Dump (type END to finish):");

        while (true) {

            String line = sc.nextLine();

            if (line.equalsIgnoreCase("END"))
                break;

            String words[] = line.trim().split("\\s+");

            // Skip offset and read hexadecimal bytes
            for (int i = 1; i < words.length && i <= 16; i++) {

                if (words[i].length() == 2 &&
                    words[i].matches("[0-9a-fA-F]{2}")) {

                    packet[count] = Integer.parseInt(words[i], 16);
                    count++;
                }
            }
        }

        // Check packet size
        if (count < 38) {
            System.out.println("Invalid or incomplete packet!");
            sc.close();
            return;
        }

        // Ethernet Layer
        System.out.println("\nETHERNET LAYER:");

        System.out.print("Destination MAC: ");
        for (int i = 0; i < 6; i++) {
            System.out.printf("%02X", packet[i]);
            if (i < 5)
                System.out.print(":");
        }

        System.out.print("\nSource MAC: ");
        for (int i = 6; i < 12; i++) {
            System.out.printf("%02X", packet[i]);
            if (i < 11)
                System.out.print(":");
        }

        // IP Layer
        System.out.println("\n\nIP LAYER:");

        System.out.print("Source IP: ");
        for (int i = 26; i < 30; i++) {
            System.out.print(packet[i]);
            if (i < 29)
                System.out.print(".");
        }

        System.out.print("\nDestination IP: ");
        for (int i = 30; i < 34; i++) {
            System.out.print(packet[i]);
            if (i < 33)
                System.out.print(".");
        }

        int protocol = packet[23];

        if (protocol == 6)
            System.out.println("\nProtocol: TCP");
        else if (protocol == 17)
            System.out.println("\nProtocol: UDP");
        else
            System.out.println("\nProtocol: Other");

        // TCP / UDP Layer
        if (protocol == 6 || protocol == 17) {

            int srcPort = packet[34] * 256 + packet[35];
            int destPort = packet[36] * 256 + packet[37];

            System.out.println("\nTRANSPORT LAYER:");
            System.out.println("Source Port: " + srcPort);
            System.out.println("Destination Port: " + destPort);
        }

        sc.close();
    }
}
