import java.net.*;
import java.util.Random;

public class SRServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(3333);
        Random rand = new Random();
        boolean[] received = new boolean[100];
        int rcvBase = 0;
        byte[] buf = new byte[1024];

        System.out.println("SR Receiver waiting on UDP port 3333...");
        while (true) {
            DatagramPacket dp = new DatagramPacket(buf, buf.length);
            ds.receive(dp);
            String msg = new String(dp.getData(), 0, dp.getLength()).trim();
            if (msg.equals("DONE")) break;

            int frame = Integer.parseInt(msg);
            if (rand.nextInt(10) < 3) { // Simulate 30% packet loss
                System.out.println("X Frame " + frame + " LOST!");
                continue;
            }

            // Buffer out-of-order frames and send individual ACK
            received[frame] = true;
            System.out.println("Buffered Frame " + frame + " -> Sending ACK " + frame);
            byte[] ack = String.valueOf(frame).getBytes();
            ds.send(new DatagramPacket(ack, ack.length, dp.getAddress(), dp.getPort()));

            // Deliver any consecutive frames now ready
            while (received[rcvBase]) {
                System.out.println("   Delivered Frame " + rcvBase + " in order");
                rcvBase++;
            }
        }
        ds.close();
    }
}