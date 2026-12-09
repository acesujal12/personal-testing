import java.io.*;
import java.net.*;
import java.util.Random;

public class GBNServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(3333);
        System.out.println("GBN Receiver waiting on port 3333...");
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Random rand = new Random();

        int expected = 0;
        String msg;
        while ((msg = in.readLine()) != null && !msg.equals("DONE")) {
            int frame = Integer.parseInt(msg);

            if (rand.nextInt(10) < 3) { // Simulate 30% packet loss
                System.out.println("X Frame " + frame + " LOST!");
            } else if (frame == expected) {
                System.out.println("Received Frame " + frame + " -> Sending ACK " + frame);
                out.println(frame);
                expected++;
            } else {
                System.out.println("Discarded out-of-order Frame " + frame + " (Expected " + expected + ")");
            }
        }
        s.close();
        ss.close();
    }
}