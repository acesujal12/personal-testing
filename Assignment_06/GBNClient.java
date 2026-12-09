import java.io.*;
import java.net.*;

public class GBNClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 3333);
        s.setSoTimeout(2000); // Wait max 2 seconds for ACK

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        int total = 6, win = 3;
        int base = 0, next = 0;

        while (base < total) {
            // 1. Send all frames in current window
            while (next < base + win && next < total) {
                System.out.println("Sent Frame " + next);
                out.println(next);
                next++;
            }

            // 2. Read ACKs, or go back to 'base' on timeout
            try {
                while (base < next) {
                    int ack = Integer.parseInt(in.readLine());
                    System.out.println("Received ACK " + ack);
                    if (ack >= base) base = ack + 1;
                }
            } catch (SocketTimeoutException e) {
                System.out.println("--- Timeout! Going back to Frame " + base + " ---");
                next = base;
            }
        }

        out.println("DONE");
        System.out.println("All frames sent successfully!");
        s.close();
    }
}